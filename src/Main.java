class Main {
	private static int nStorage = 0; /* S */
	private static int nCustomers = 0; /* Z */
	private static int nRoutes = 0; /* C */
	private static int nTypes = 0; /* D */
	private static int nTasks = 0; /* P */

	private static Route[] routes;

	private static Parser parser;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		if (args.length > 1) {
			System.err.println("[ERR] Too many Arguments");
			System.exit(1);
		}

		String filepath = args[0];
		parser = new Parser();
		parser.parse_file(filepath);
		System.out.println(parser);
	}
}
