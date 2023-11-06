import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Vyjme potřebné informace ze vstupního souboru
 *
 * @author Tomáš Tobrman
 */
public class Parser {
	/** Znak určující začátek komentáře */
	public static final char COMMENT_START_CHAR = '\u2744';
	/** Znak určující konec komentáře */
	public static final char COMMENT_END_CHAR = '\u26CF';

	/**
	 * Prázdný konstruktor, vytvoří instanci třídy
	 */
	public Parser() {
	}

	/**
	 * Přeskakuje komentáře ve vstupním souboru
	 * 
	 * @param bf      instance třídy {@link BufferedReader}
	 * @param start_c čtený počáteční znak
	 * @return čtený znak po komentáři
	 * @throws IOException výjimka při čtení znaku
	 */
	private static int parseCharacter(BufferedReader bf, int start_c) throws IOException {
		int c = start_c;
		int n_comment = c == COMMENT_START_CHAR ? 1 : 0;
		while (n_comment > 0) {
			c = bf.read();
			if (c == COMMENT_START_CHAR) {
				n_comment++;
			} else if (c == COMMENT_END_CHAR) {
				n_comment--;
				c = ' ';
			}
		}
		return c;

	}

	/**
	 * Převede řetězec na číselnou hodnotu
	 * 
	 * @param s vstupní řetězec
	 * @return číselnou hodnotu v řetězci,
	 *         nebo {@link Double.NaN}, pokud hodnota v řetězci není platným číslem
	 */
	private static double parseNumber(String s) {
		double result;
		try {
			result = Double.valueOf(s).doubleValue();
		} catch (NumberFormatException e) {
			result = Double.NaN;
		}
		return result;
	}

	/**
	 * Tvoří řetězec jednoho slova ze vstupu znaků
	 *
	 * @param bf      instance třídy {@link BufferedReader}
	 * @param start_c čtený počáteční znak
	 * @return vytvořený řetězec
	 * @throws IOException
	 */
	private static String parseString(BufferedReader bf, int start_c) throws IOException {
		String str = "";
		int c = start_c;
		while (!Character.isWhitespace(c)) {
			str += (char) c;
			c = bf.read();
			c = parseCharacter(bf, c);
		}
		return str.trim();
	}

	/** Fronta čísel */
	private Queue<Double> _dataNumbers;

	/** Fronta řetězců */
	private Queue<String> _dataLabels;

	/**
	 * Tvoří ze vstupního souboru fronty číselných hodnot a řetězců
	 *
	 * @param filepath cesta ke vstupnímu souboru
	 * @return true, pokud se operace podařila,
	 *         jinak false
	 */
	public boolean parse_file(String filepath) {
		_dataNumbers = new LinkedList<Double>();
		_dataLabels = new LinkedList<String>();

		try (BufferedReader bf = new BufferedReader(new FileReader(filepath))) {
			int c;
			double f;
			String s;
			do {
				c = bf.read();
				c = parseCharacter(bf, c);
				if (c == -1)
					break;

				s = parseString(bf, c);
				if (s.isBlank())
					continue;

				f = parseNumber(s);

				if (Double.isNaN(f)) {
					_dataLabels.offer(s);
				} else {
					_dataNumbers.offer(f);
				}
			} while (c != -1);

		} catch (IOException e) {
			System.err.println(e.getMessage());
			return false;
		}

		return true;
	}

	/**
	 * Poskytne další číslo ve frontě
	 * 
	 * @return číslo
	 */
	public double nextNumber() {
		return _dataNumbers.poll();
	}

	/**
	 * Poskytne další řetězec ve frontě
	 * 
	 * @return řetězec
	 */
	public String nextLabel() {
		return _dataLabels.poll();
	}

	/**
	 * Velikost číselné fronty
	 *
	 * @return počet číselných hodnot
	 */
	public int getSizeNumbers() {
		return _dataNumbers.size();
	}

	/**
	 * Velikost řetězcové fronty
	 * 
	 * @return počet řetězců
	 */
	public int getSizeLabels() {
		return _dataLabels.size();
	}

	@Override
	public String toString() {
		return _dataLabels.toString() + "\n" + _dataNumbers.toString();
	}
}
