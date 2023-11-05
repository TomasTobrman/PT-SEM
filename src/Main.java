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
	public static Queue<Task> tasks;
	public static Queue<Transport> onTheWay;

	public static List<Queue<Event>> event_bus;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("[ERR] Missing Arguments: <filepath>");
			System.exit(1);
		}

		event_bus = new ArrayList<Queue<Event>>();

		create(args[0]);

		process_next_task();

		// Queue<Event> q = null;
		// for (int time = 0;; time++) {
		// q = event_bus.get(time);
		// if (q == null)
		// continue;
		//
		// while (!q.isEmpty()) {
		// Event e = q.poll();
		// e.process(tasks.poll());
		// }
		// }
	}

	public static void add_event(int time, Event event) {
		if (event_bus.get(time) != null) {
			event_bus.get(time).offer(event);
			return;
		}

		Queue q = new LinkedList<Event>();
		q.offer(event);
		event_bus.add(time, q);
	}

	static void process_task(Task task) {
		System.out.println(task);
	}

	/*
	 * TODO: implement
	 * - store tasks being processed
	 */
	static boolean process_next_task() {
		if (tasks.isEmpty()) {
			System.out.println("All tasks were processed");
			return false;
		}

		Task task = tasks.poll();

		System.out.println(String.format(
				"Cas: %d, Pozadavek: %d, Zakaznik: %d, Pocet pytlu: %d, Deadline: %d",
				task.timeStart, task.id, task.iCustomer, task.cargo, task.timeStart + task.timeEnd));

		int j = task.iCustomer + nStorage;
		double min_dist = graph.INF, cur_dist;
		double min_dijk = graph.INF, cur_dijk;
		int near_i = 1;
		for (int i = 1; i <= nStorage; i++) {
			cur_dist = graph.getNode(i).dist_sq(graph.getNode(j));
			if (cur_dist > min_dist)
				continue;

			// air distance is for now shortest
			min_dist = cur_dist;

			// can calculate dijkstra
			double[] path = graph.dijkstra(i, j);
			cur_dijk = path[nStorage + nCustomers];

			if (cur_dijk > min_dijk)
				continue;

			// graph distance is for now shortest
			min_dijk = cur_dijk;
			near_i = i;
			// System.out.println(String.format("[%d -> %d] : %.2f (%.2f)",
			// j, near_i, min_dijk, min_dist));
		}
		Storage storage = (Storage) graph.getNode(near_i);
		Transport transport = storage.get_stored_transport(min_dijk * 2); // to and from
		if (transport == null) {
			int i = 0;
			do {
				transport = generate_new_transport();
				i++;
			} while (i < 100 && transport.type.distance < min_dijk * 2);
			if (i >= 100) {
				System.err.println("[ERR] No suitable transport for the task");
				return false;
			}
		}

		if (storage.send_transport(task.timeStart, transport, task.cargo, near_i, j, min_dijk)) {
			// onTheWay.offer(transport);
			Customer customer = (Customer) graph.getNode(j);
			customer.receive_transport(transport);
		}

		return true;
	}

	static TransportType get_random_transport_type() {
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

	static Transport generate_new_transport() {
		return new Transport(get_random_transport_type());
	}

	static void print_all() {
		System.out.println(graph);
		System.out.println(Arrays.toString(transportTypes));
		System.out.println(tasks);
	}

	static void create(String filepath) {
		parser = new Parser();
		parser.parse_file(filepath);

		onTheWay = new PriorityQueue<Transport>(
				(a, b) -> (int) (a.time_to_destination() - b.time_to_destination()));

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
		tasks = new PriorityQueue<Task>(nTasks, (a, b) -> (int) (a.timeStart - b.timeStart));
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
