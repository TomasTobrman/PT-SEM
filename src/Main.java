import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

/**
 * Program dostává v souboru zadané informace o skladech a zákaznících, cesty
 * mezi nimi, druhy transportačních vozidel, a seznam požadavků zákazníků o
 * náklad ze skladů.
 * Hlavní třída programu.
 *
 * @author Tomáš Tobrman, Ondřej Šimek
 */
class Main {
	/** Počet skladů (S) */
	public static int nStorage = 0;
	/** Počet zákazníků (Z) */
	public static int nCustomers = 0;
	/** Počet cest (C) */
	public static int nRoutes = 0;
	/** Počet druhů vozidel (D) */
	public static int nTypes = 0;
	/** Počet požadavků (P) */
	public static int nTasks = 0;
	/** Velikost grafu */
	public static int graphSize = 0;

	/** Třída {@link Parser} pro vytažení informací ze vstupního souboru */
	public static Parser parser;
	/** Graf mapy */
	public static Graph graph;

	/** Druhy transportačních vozidel */
	public static TransportType[] transportTypes;
	/** Fronta požadavků */
	public static Queue<Task> tasks; // TODO: maybe separate into "unprocessed" and "in progress"

	private static int timePrevious = 0;

	/**
	 * Výchozí bod programu
	 * 
	 * @param args vstupní argumenty
	 */
	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		createAll(args[0]);

		while (!tasks.isEmpty()) {
			if (!processTask(tasks.poll()))
				return;
		}
	}

	/**
	 * Zpracování požadavku
	 *
	 * @param task požadavek ke zpracování
	 * @return true, zda byl požadavek v pořádku zpracován,
	 *         jinak false
	 */
	static boolean processTask(Task task) {
		if (task == null)
			return false;

		if (timePrevious != task.time()) {
			timePrevious = task.time();
			System.out.println();
		}

		switch (task.state()) {
			case NOT_STARTED:
				task.start(task.timeStart);
				tasks.offer(task);
				return true;
			case WAITING:
				break;
			case PASSING:
				task.passing(task.time(), graph);
				tasks.offer(task);
				return true;
			case IN_PROGRESS:
				task.recieved(task.time());
				tasks.offer(task);
				return true;
			case RETURNING:
				((Storage) graph.getNode(task.iStorage())).storeTransport(task.returned(task.time()));
				return true;
			default:
				return false;
		}

		int iCustomer = task.iCustomer + nStorage;
		Customer customer = (Customer) graph.getNode(iCustomer);

		// dijkstra
		double min_dist = graph.INF, cur_dist;
		double min_dijk = graph.INF, cur_dijk;
		int iStorage = 0;
		Stack<Integer> stack = new Stack<>();
		for (int i = 1; i <= nStorage; i++) {
			if (((Storage) graph.getNode(i)).max_stock < task.cargo)
				continue;

			cur_dist = graph.getNode(i).dist_sq(graph.getNode(iCustomer));
			if (cur_dist > min_dist)
				continue;

			// air distance is for now shortest
			min_dist = cur_dist;

			// can calculate dijkstra
			stack = new Stack<>();
			double[] way = graph.dijkstra(i, iCustomer);
			int now = iCustomer;
			while (now > 0) {
				if (now > nStorage) {
					stack.push(now);
				}
				now = (int) way[now - 1];
			}
			cur_dijk = way[nStorage + nCustomers];

			if (cur_dijk > min_dijk)
				continue;

			// graph distance is for now shortest
			min_dijk = cur_dijk;
			// update nearest storage
			iStorage = i;
		}

		if (iStorage == 0) {
			System.err.println(String.format(
					"Cas: %d, Zakaznik %d umrzl zimou, protoze jezdit s koleckem je hloupost, konec",
					task.time(), task.iCustomer));
			return false;
		}

		Storage storage = (Storage) graph.getNode(iStorage);
		Transport transport = storage.getStoredTransport(min_dijk * 2);

		int ti = 0;
		while (transport == null || (transport.type.distance < min_dijk * 2 && ti < 100)) {
			transport = new Transport(getRandomTransportType(task.time(), task.iCustomer));
			ti++;
		}

		if (ti >= 100) {
			System.err.println(String.format(
					"Cas: %d, Zakaznik %d umrzl zimou, protoze jezdit s koleckem je hloupost, konec",
					task.time(), task.iCustomer));
			return false;
		}

		task.process(task.timeStart, transport, storage, customer, min_dijk, stack, graph);
		tasks.offer(task);
		return true;
	}

	/**
	 * Náhodně vybere druh transportačního vozidla
	 *
	 * @return druh vozidla
	 */
	static TransportType getRandomTransportType(int time, int iCustomer) {
		Random r = new Random();
		double rn = r.nextDouble(), d = 0;
		for (TransportType tt : transportTypes) {
			d += tt.typeAmount;
			if (rn <= d)
				return tt;
		}
		return null;
	}

	/**
	 * Vytvoří všechny instance potřebné ke zpracování úlohy programu
	 *
	 * @param filepath cesta ke vstupnímu souboru
	 */
	static void createAll(String filepath) {
		parser = new Parser();
		parser.parse_file(filepath);

		{
			nStorage = (int) parser.nextNumber();
			Storage[] storage = new Storage[nStorage];
			for (int i = 0; i < nStorage; i++) {
				storage[i] = new Storage(i + 1,
						parser.nextNumber(),
						parser.nextNumber(),
						(int) parser.nextNumber(),
						(int) parser.nextNumber(),
						(int) parser.nextNumber());
			}

			nCustomers = (int) parser.nextNumber();
			Customer[] customers = new Customer[nCustomers];
			for (int i = 0; i < nCustomers; i++) {
				customers[i] = new Customer(i + nStorage + 1, parser.nextNumber(), parser.nextNumber());
			}

			Node[] nodes = new Node[nStorage + nCustomers];
			for (int i = 0; i < nStorage; i++)
				nodes[i] = storage[i];
			for (int i = 0; i < nCustomers; i++)
				nodes[i + nStorage] = customers[i];

			nRoutes = (int) parser.nextNumber();
			Route[] routes = new Route[nRoutes];
			for (int t = 0; t < nRoutes; t++) {
				int _i = (int) parser.nextNumber();
				int _j = (int) parser.nextNumber();
				routes[t] = new Route(_i, _j, nodes[_i - 1].dist(nodes[_j - 1]));
			}

			graph = new Graph(nodes, routes);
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
					(int) parser.nextNumber(),
					parser.nextNumber());
		}

		nTasks = (int) parser.nextNumber();
		tasks = new PriorityQueue<Task>(nTasks);
		for (int i = 0; i < nTasks; i++) {
			tasks.offer(new Task(i + 1,
					(int) parser.nextNumber(),
					(int) parser.nextNumber(),
					(int) parser.nextNumber(),
					(int) parser.nextNumber()));
		}
	}
}
