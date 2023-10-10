import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Queue;

class Main {
	private static int n_storage = 0; /* S */
	private static int n_customers = 0; /* Z */
	private static int n_routs = 0; /* C */
	private static int n_types = 0; /* D */
	private static int n_tasks = 0; /* P */

	private static Path[] paths;

	private static int i_line_char = 0;

	private static Queue<Double> args_double;
	private static Queue<String> args_string;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("Missing Arguments: <filepath>");
			System.exit(1);
		}

		if (args.length > 1) {
			System.err.println("Invalid Arguments");
			System.exit(1);
		}

		String filepath = args[0];

		args_double = new LinkedList<Double>();
		args_string = new LinkedList<String>();

		try (BufferedReader bf = new BufferedReader(new FileReader(filepath))) {
			int c;
			double f;
			String s;
			do {
				c = bf.read();
				c = parse_character(bf, c);
				if (c == -1)
					break;

				s = parse_string(bf, c);
				if (s.isBlank())
					continue;

				f = parse_number(s);

				if (Double.isNaN(f)) {
					args_string.offer(s);
				} else {
					args_double.offer(f);
				}
			} while (c != -1);

		} catch (IOException e) {
			System.err.println(e.getMessage());
		}

		System.out.println(args_string);

		System.out.println(args_double);
	}

	private static int parse_character(BufferedReader bf, int start_c) throws IOException {
		int c = start_c;
		int n_comment = c == '❄' ? 1 : 0;
		while (n_comment > 0) {
			c = bf.read();
			if (c == '❄') {
				n_comment++;
			} else if (c == '⛏') {
				n_comment--;
				c = ' ';
			}
		}
		return c;

	}

	private static double parse_number(String s) {
		double result;
		try {
			result = Double.valueOf(s);
		} catch (NumberFormatException e) {
			result = Double.NaN;
		}
		return result;
	}

	private static String parse_string(BufferedReader bf, int start_c) throws IOException {
		String str = "";
		int c = start_c;
		while (!Character.isWhitespace(c)) {
			str += (char) c;
			c = bf.read();
			c = parse_character(bf, c);
		}
		return str.trim();
	}
}
