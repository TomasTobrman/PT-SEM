import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

class Main {
	private static int n_storage = 0; /* S */
	private static int n_customers = 0; /* Z */
	private static int n_routs = 0; /* C */
	private static int n_types = 0; /* D */
	private static int n_tasks = 0; /* P */

	private static Path[] paths;

	private static int i_line_char = 0;

	public static void main(String[] args) {
		try {
			Files.deleteIfExists(Paths.get(Logger.get_filepath()));
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}

		if (args.length < 1) {
			Logger.log(Logger.Type.FATAL, "Missing Arguments: <filepath>");
			return;
		}

		if (args.length > 1) {
			Logger.log(Logger.Type.FATAL, "Invalid Arguments");
			return;
		}

		String filepath = args[0];

		try (BufferedReader bf = new BufferedReader(new FileReader(filepath))) {
			Logger.log(Logger.Type.INFO, "Reading file \"%s\"", filepath);
			int c;
			do {
				c = parse_char(bf);
				System.out.print((char) c);
			} while (c != -1);
			Logger.log(Logger.Type.INFO, "EOF \"%s\"", filepath);
		} catch (IOException e) {
			Logger.log(Logger.Type.FATAL, e.getMessage());
		}
	}

	private static int parse_char(BufferedReader bf) throws IOException {
		int c = bf.read();
		if (c == '❄') {
			while (c != '⛏') {
				c = bf.read();
			}
			c = bf.read();
		}
		return c;
	}
}
