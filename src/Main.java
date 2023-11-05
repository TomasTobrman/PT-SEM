import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;

class Main {
	public static int nStorage = 0; /* S */
	public static int nCustomers = 0; /* Z */
	public static int nRoutes = 0; /* C */
	public static int nTypes = 0; /* D */
	public static int nTasks = 0; /* P */
	public static int graphSize = 0;

	public static Parser parser;
	public static Graph graph;

	public static TransportType[] transportTypes;
	public static Queue<Task> tasks; // TODO: maybe separate into "unprocessed" and "in progress"

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		createAll(args[0]);

		while (!tasks.isEmpty()) {
			processTask(tasks.poll());
		}
	}

	static Storage getNearestStorage(int from) {
		double min_dist = graph.INF, cur_dist;
		double min_dijk = graph.INF, cur_dijk;
		int near_i = 1;
		for (int i = 1; i <= nStorage; i++) {
			cur_dist = graph.getNode(i).dist_sq(graph.getNode(from));
			if (cur_dist > min_dist)
				continue;

			// air distance is for now shortest
			min_dist = cur_dist;

			// can calculate dijkstra
			cur_dijk = graph.dijkstra(i, from)[nStorage + nCustomers];

			if (cur_dijk > min_dijk)
				continue;

			// graph distance is for now shortest
			min_dijk = cur_dijk;
			near_i = i;
			// System.out.println(String.format("[%d -> %d] : %.2f (%.2f)",
			// j, near_i, min_dijk, min_dist));
		}
		return (Storage) graph.getNode(near_i);
	}

	static double[] getShortestPath(int from, int to) {
		return graph.dijkstra(from, to);
	}

	static boolean processTask(Task task) {
		if (task == null)
			return false;

		if (task.inProgress()) {
			task.end();
			return true;
		}

		task.start(task.timeStart);

		int iCustomer = task.iCustomer + nStorage;
		Customer customer = (Customer) graph.getNode(iCustomer);
		Storage storage = getNearestStorage(iCustomer);
		int iStorage = storage.i;

		double[] path = getShortestPath(iStorage, iCustomer);
		double distance = path[nStorage + nCustomers];

		Transport transport = storage.getStoredTransport(distance * 2);

		int ti = 0;
		while (transport == null || (transport.type.distance < distance * 2 && ti < 100)) {
			transport = new Transport(getRandomTransportType());
		}

		if (ti >= 100) {
			System.err.println("[ERR] No suitable transport for the task");
			return false;
		}

		task.process(task.timeStart, transport, storage, customer, distance);
		tasks.offer(task);

		return true;
	}

	static TransportType getRandomTransportType() {
		Random r = new Random();
		double rn = r.nextDouble(), d = 0;
		for (TransportType tt : transportTypes) {
			d += tt.typeAmount;
			if (rn <= d)
				return tt;
		}
		System.err.println("[ERR] Could not generate a transport type");
		return null;
	}

	static void printAll() {
		System.out.println(graph);
		System.out.println(Arrays.toString(transportTypes));
		System.out.println(tasks);
	}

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
			// graph.floydWarshall();
			// graph.floydwarshall_cached();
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
		// tasks = new LinkedList<Task>();
		for (int i = 0, time = 0; i < nTasks; i++) {
			time = (int) parser.nextNumber();
			Task t = new Task(i + 1, time,
					(int) parser.nextNumber(),
					(int) parser.nextNumber(),
					(int) parser.nextNumber());
			tasks.offer(t);
			// add_event(time, (args) -> {
			// if (args.length < 1)
			// return;
			// if (args[0] instanceof Task)
			// process_task((Task) args[0]);
			// });
		}
	}
}
