import java.util.Arrays;

class Main {
	private static int nStorage = 0; /* S */
	private static int nCustomers = 0; /* Z */
	private static int nRoutes = 0; /* C */
	private static int nTypes = 0; /* D */
	private static int nTasks = 0; /* P */

	private static Parser parser;

	private static Storage[] storage;
	private static Customer[] customers;
	private static Route[] routes;
	private static TransportType[] transportTypes;
	private static Task[] tasks;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		String filepath = args[0];
		parser = new Parser();
		parser.parse_file(filepath);
		// System.out.println(parser);
		create(parser);
		print_all();
	}

	static void print_all() {
		System.out.println(Arrays.toString(storage));
		System.out.println(Arrays.toString(customers));
		System.out.println(Arrays.toString(routes));
		System.out.println(Arrays.toString(transportTypes));
		System.out.println(Arrays.toString(tasks));
	}

	static void create(Parser parser) {
		nStorage = (int) parser.nextNumber();
		storage = new Storage[nStorage];
		for (int i = 0; i < nStorage; i++) {
			storage[i] = new Storage(i + 1,
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber());
		}

		nCustomers = (int) parser.nextNumber();
		customers = new Customer[nCustomers];
		for (int i = 0; i < nCustomers; i++) {
			customers[i] = new Customer(i + 1, parser.nextNumber(), parser.nextNumber());
		}

		nRoutes = (int) parser.nextNumber();
		routes = new Route[nRoutes];
		for (int i = 0; i < nRoutes; i++) {
			routes[i] = new Route((int) parser.nextNumber(), (int) parser.nextNumber());
		}

		nTypes = (int) parser.nextNumber();
		transportTypes = new TransportType[nTypes];
		for (int i = 0; i < nTypes; i++) {
			transportTypes[i] = new TransportType(i + 1,
					parser.nextLabel(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber());
		}

		nTasks = (int) parser.nextNumber();
		tasks = new Task[nTasks];
		for (int i = 0; i < nTasks; i++) {
			tasks[i] = new Task(i + 1,
					parser.nextNumber(),
					(int) parser.nextNumber(),
					parser.nextNumber(),
					parser.nextNumber());
		}
	}
}
