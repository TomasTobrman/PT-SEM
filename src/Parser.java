import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Queue;

public class Parser {
	/** Character indicating start of a comment */
	public static final char COMMENT_START_CHAR = '\u2744';
	/** Character indicating end of a comment */
	public static final char COMMENT_END_CHAR = '\u26CF';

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

	private static double parseNumber(String s) {
		double result;
		try {
			result = Double.valueOf(s).doubleValue();
		} catch (NumberFormatException e) {
			result = Double.NaN;
		}
		return result;
	}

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

	private Queue<Double> _dataNumbers;

	private Queue<String> _dataLabels;

	/**
	 * Parse a file into String labels and Double numbers.
	 *
	 * @param filepath String path to a file
	 * @return 0 success,
	 *         1 error
	 */
	public int parse_file(String filepath) {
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
			return 1;
		}

		return 0;
	}

	public double nextNumber() {
		return _dataNumbers.poll();
	}

	public String nextLabel() {
		return _dataLabels.poll();
	}

	public int getSizeNumbers() {
		return _dataNumbers.size();
	}

	public int getSizeLabels() {
		return _dataLabels.size();
	}

	@Override
	public String toString() {
		return _dataLabels.toString() + "\n" + _dataNumbers.toString();
	}
}
