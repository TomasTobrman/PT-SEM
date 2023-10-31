import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

class Main {
	public static int nStorage = 0; /* S */
	public static int nCustomers = 0; /* Z */
	public static int nRoutes = 0; /* C */
	public static int nTypes = 0; /* D */
	public static int nTasks = 0; /* P */
	public static int graphSize = 0;

	public static Parser parser;
	public static Graph graph;

	public static Node[] nodes;
	public static Route[] routes;
	public static TransportType[] transportTypes;
	public static Queue<Task> tasks;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		create(args[0]);
		print_all();
	}

	static void print_all() {
		// System.out.println(Arrays.toString(storage));
		// System.out.println(Arrays.toString(customers));
		// System.out.println(graph);
		System.out.println(Arrays.toString(routes));
		// System.out.println(Arrays.toString(transportTypes));
		// System.out.println(tasks);
	}

	static void create(String filepath) {
		parser = new Parser();
		parser.parse_file(filepath);

		{
			nStorage = (int) parser.nextNumber();
			Storage[] storage = new Storage[nStorage];
			for (int i = 0; i < nStorage; i++) {
				storage[i] = new Storage(i + 1,
						parser.nextNumber(),
						parser.nextNumber(),
						parser.nextNumber(),
						parser.nextNumber(),
						parser.nextNumber());
			}

			nCustomers = (int) parser.nextNumber();
			Customer[] customers = new Customer[nCustomers];
			for (int i = 0; i < nCustomers; i++) {
				customers[i] = new Customer(i + nStorage + 1, parser.nextNumber(), parser.nextNumber());
			}

			nodes = new Node[nStorage + nCustomers];
			for (int i = 0; i < nStorage; i++)
				nodes[i] = storage[i];
			for (int i = 0; i < nCustomers; i++)
				nodes[i + nStorage] = customers[i];
		}

		nRoutes = (int) parser.nextNumber();
		routes = new Route[nRoutes];
		// graphSize = nStorage + nCustomers;
		// graph = new Graph(graphSize);
		for (int i = 0; i < nRoutes; i++) {
			routes[i] = new Route((int) parser.nextNumber(), (int) parser.nextNumber());
			// graph.add(routes[i].get_i(), routes[i].get_j());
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
		// tasks = new LinkedList<Task>();
		tasks = new PriorityQueue<Task>(nTasks, (a, b) -> {
			return a.getTimeStart() - b.getTimeStart();
		});
		for (int i = 0; i < nTasks; i++) {
			tasks.add(new Task(i + 1,
					(int) parser.nextNumber(),
					(int) parser.nextNumber(),
					(int) parser.nextNumber(),
					(int) parser.nextNumber()));
		}
	}
}
