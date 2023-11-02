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

/** https://dzone.com/articles/using-memory-mapped-file-huge */
// TODO: cleanup + reimplement to own solution
public class CachedMatrix implements Closeable {
	private static final int MAPPING_SIZE = 1 << 30;
	private final RandomAccessFile raf;
	private final int width;
	private final int height;
	private final List<MappedByteBuffer> mappings = new ArrayList();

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

	protected long position(int x, int y) {
		return (long) y * width + x;
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public double get(int x, int y) {
		assert x >= 0 && x < width;
		assert y >= 0 && y < height;
		long p = position(x, y) * 8;
		int mapN = (int) (p / MAPPING_SIZE);
		int offN = (int) (p % MAPPING_SIZE);
		return mappings.get(mapN).getDouble(offN);
	}

	public void set(int x, int y, double d) {
		assert x >= 0 && x < width;
		assert y >= 0 && y < height;
		long p = position(x, y) * 8;
		int mapN = (int) (p / MAPPING_SIZE);
		int offN = (int) (p % MAPPING_SIZE);
		mappings.get(mapN).putDouble(offN, d);
	}

	public void close() throws IOException {
		for (MappedByteBuffer mapping : mappings)
			clean(mapping);
		raf.close();
	}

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

	private void clean(MappedByteBuffer mapping) {
		if (mapping == null)
			return;
		Object bufferCleaner = ((sun.nio.ch.DirectBuffer) mapping).cleaner();
		try {
			if (bufferCleaner != null) {
				cleanMethod.invoke(bufferCleaner);
			}
		} catch (InvocationTargetException | IllegalAccessException e) {
			throw new Error(e);
		}
	}
}
