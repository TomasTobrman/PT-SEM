import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.Cleaner;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

/**
 * Velká matice ukládaná do souboru
 * 
 * @author https://dzone.com/articles/using-memory-mapped-file-huge
 */
// TODO: cleanup + reimplement to own solution
public class CachedMatrix implements Closeable {
	/** Velikost mapované části souboru */
	private static final int MAPPING_SIZE = 1 << 30;
	/** Soubor s náhodným přístupem */
	private final RandomAccessFile raf;
	/** Šířka matice */
	private final int width;
	/** Výška matice */
	private final int height;
	/** Seznam mapovaných částí souboru */
	private final List<MappedByteBuffer> mappings = new ArrayList<>();

	/**
	 * Vytvoří matici
	 * 
	 * @param filename cesta k souboru matice
	 * @param width    šířka matice
	 * @param height   výška matice
	 * @throws IOException výjimka při otevření souboru
	 */
	public CachedMatrix(String filename, int width, int height) throws IOException {
		this.raf = new RandomAccessFile(filename, "rw");
		try {
			this.width = width;
			this.height = height;
			long size = 8L * width * height;
			for (long offset = 0; offset < size; offset += MAPPING_SIZE) {
				long size2 = Math.min(size - offset, MAPPING_SIZE);
				mappings.add(raf.getChannel().map(FileChannel.MapMode.READ_WRITE, offset, size2));
			}
		} catch (IOException e) {
			raf.close();
			throw e;
		}
	}

	/**
	 * Spočte lineární pozici v souboru podle dvourozměrných souřadnic
	 *
	 * @param x horizontální index
	 * @param y vertikální index
	 * @return pozice v souboru
	 */
	protected long position(int x, int y) {
		return (long) y * width + x;
	}

	/**
	 * Poskytne šířku matice
	 * 
	 * @return šířka matice
	 */
	public int width() {
		return width;
	}

	/**
	 * Poskytne výšku matice
	 * 
	 * @return výška matice
	 */
	public int height() {
		return height;
	}

	/**
	 * Poskytne hodnotu v matici na pozici {x, y}
	 * 
	 * @param x horizontální index
	 * @param y vertikální index
	 * @return hodnota v matici
	 */
	public double get(int x, int y) {
		assert x >= 0 && x < width;
		assert y >= 0 && y < height;
		long p = position(x, y) * 8;
		int mapN = (int) (p / MAPPING_SIZE);
		int offN = (int) (p % MAPPING_SIZE);
		return mappings.get(mapN).getDouble(offN);
	}

	/**
	 * Nastaví hodnotu v matici na pozici {x, y}
	 * 
	 * @param x horizontální index
	 * @param y vertikální index
	 * @param d hodnota
	 */
	public void set(int x, int y, double d) {
		assert x >= 0 && x < width;
		assert y >= 0 && y < height;
		long p = position(x, y) * 8;
		int mapN = (int) (p / MAPPING_SIZE);
		int offN = (int) (p % MAPPING_SIZE);
		mappings.get(mapN).putDouble(offN, d);
	}

	/**
	 * Uzavře otevřený soubor a vyčistí paměť
	 * 
	 * @throws IOException výjimka při uzavírání souboru
	 */
	public void close() throws IOException {
		for (MappedByteBuffer mapping : mappings)
			clean(mapping);
		raf.close();
	}

	/** Reflexe čistící metody */
	static final Method cleanMethod;
	static {
		try {
			Class<?> cleanerOrCleanable;
			try {
				cleanerOrCleanable = Class.forName("sun.misc.Cleaner");
			} catch (ClassNotFoundException e1) {
				try {
					cleanerOrCleanable = Class.forName("java.lang.ref.Cleaner$Cleanable");
				} catch (ClassNotFoundException e2) {
					e2.addSuppressed(e1);
					throw e2;
				}
			}
			cleanMethod = cleanerOrCleanable.getDeclaredMethod("clean");
		} catch (Exception e) {
			throw new Error(e);
		}
	}

	/**
	 * Vyčištění mapovaných částí souboru z paměti
	 * 
	 * @param mapping mapovaná část souboru
	 */
	private void clean(MappedByteBuffer mapping) {
		/*
		 * if (mapping == null)
		 * return;
		 * Object bufferCleaner = ((sun.nio.ch.DirectBuffer) mapping).cleaner();
		 * try {
		 * if (bufferCleaner != null) {
		 * cleanMethod.invoke(bufferCleaner);
		 * }
		 * } catch (InvocationTargetException | IllegalAccessException e) {
		 * throw new Error(e);
		 * }
		 */
	}
}
