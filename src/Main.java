
class Main {
	private static int nStorage = 0; /* S */
	private static int nCustomers = 0; /* Z */
	private static int nRoutes = 0; /* C */
	private static int nTypes = 0; /* D */
	private static int nTasks = 0; /* P */

	private static Route[] routes;

	private static Parser parser;

	private static Storage[] storage;
	private static Customer[] customer;
	private static Route[] route;
	private static TransportType[] transportType;
	private static Task[] task;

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

		storageCreation();
		customerCreation();
		routesCreation();
		transportTypeCreation();
		taskCreation();
		
		System.out.println("hello");
	}

	static void storageCreation(){
		double n = parser.nextNumber();
		nStorage = (int) Math.round(n);
		storage = new Storage[nStorage];

		for (int i=0; i<nStorage; i++){
			int numberOfStorage = i+1; 
			double posx = parser.nextNumber();
			double posy = parser.nextNumber();
			double stock = parser.nextNumber();
			double restockTime = parser.nextNumber();
			double loadUnloadTime = parser.nextNumber();
			storage[i] = new Storage(numberOfStorage, posx, posy, stock, restockTime, loadUnloadTime);

		}
		
	}
	static void customerCreation() {
		double n = parser.nextNumber();
		nCustomers = (int) Math.round(n);
		customer = new Customer[nCustomers];

		for (int i=0; i<nCustomers; i++){
			int numberOfCustomer = i+1; 
			double posx = parser.nextNumber();
			double posy = parser.nextNumber();
			customer[i] = new Customer(numberOfCustomer, posx, posy);

		}
	}
	static void routesCreation(){
		double n = parser.nextNumber();
		nRoutes = (int) Math.round(n);
		route = new Route[nRoutes];

		for (int i=0; i<nRoutes; i++){
			double iStorage = parser.nextNumber();
			double iCustomer = parser.nextNumber();
			route[i] = new Route(iStorage, iCustomer);

		}
	}
	static void transportTypeCreation(){
		double n = parser.nextNumber();
		nTypes = (int) Math.round(n);
		transportType = new TransportType[nTypes];

		for (int i=0; i<nTypes; i++){
			int numberOfWheel = i+1; 
			String label = parser.nextLabel();
			double speedMin = parser.nextNumber(); 
			double speedMax = parser.nextNumber(); 
			double distMin = parser.nextNumber(); 
			double distMax = parser.nextNumber(); 
	 		double timeRepair = parser.nextNumber();
	 		double cargoMax = parser.nextNumber(); 
			double typeAmount = parser.nextNumber(); 
			transportType[i] = new TransportType(numberOfWheel, label, speedMin, speedMax, distMin, distMax, timeRepair, cargoMax, typeAmount);


		}
	}
	static void taskCreation(){
		double n = parser.nextNumber();
		nTasks = (int) Math.round(n);
		task = new Task[nTasks];

		for (int i=0; i<nTasks; i++){
			int numberOfTask = i+1; 
			double timeStart = parser.nextNumber(); 
			double iCustomer = parser.nextNumber(); 
			double nCargo = parser.nextNumber(); 
			double timeEnd = parser.nextNumber(); 
			task[i] = new Task(numberOfTask, timeStart, iCustomer, nCargo, timeEnd);
		}
			

		
	}

}
