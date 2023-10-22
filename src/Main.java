
class Main {
	private static double nStorage = 0; /* S */
	private static double nCustomers = 0; /* Z */
	private static double nRoutes = 0; /* C */
	private static double nTypes = 0; /* D */
	private static double nTasks = 0; /* P */

	private static Route[] routes;

	private static Parser parser;

	private Storage storage;
	private Customer customer;
	private Route route;
	private TransportType transportType;
	private Task task;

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
		
	}

	void static storageCreation(){
		nStorage = nextNumber();

		for (int i=0; i<nStorage; i++){
			int numberOfStorage = i+1; 
			double posx = nextNumber();
			double posy = nextNumber();
			double stock = nextNumber();
			double restockTime = nextNumber();
			double loadUnloadTime = nextNumber();
			storage = new Storage(numberOfStorage, posx, posy, stock, restockTime, loadUnloadTime);

		}
		
	}
	void static customerCreation() {
		nCustomers = nextNumber();

		for (int i=0; i<nCustomers; i++){
			int numberOfCustomer = i+1; 
			double posx = nextNumber();
			double posy = nextNumber();
			customer = new Customer(numberOfCustomer, posx, posy);

		}
	}
	void static routesCreation(){
		nRoutes = nextNumber();

		for (int i=0; i<nRoutes; i++){
			double iStorage = nextNumber();
			double iCustomer = nextNumber();
			route = new Route(iStorage, iCustomer);

		}
	}
	void static transportTypeCreation(){
		nTypes = nextNumber();

		for (int i=0; i<nTypes; i++){
			int numberOfWheel = i+1; 
			String label = nextLabel();
			double speedMin = nextNumber(); 
			double speedMax = nextNumber(); 
			double distMin = nextNumber(); 
			double distMax = nextNumber(); 
	 		double timeRepair = nextNumber();
	 		double cargoMax = nextNumber(); 
			double typeAmount = nextNumber(); 
			transportType = new TransportType(numberOfWheel, speedMin, speedMax, distMin, distMax, timeRepairl, cargoMax, typeAmount);


		}
	}
	void static taskCreation(){
		nTasks = nextNumber();

		for (int i=0; i<nTasks; i++){
			int numberOfTask = i+1; 
			double timeStart = nextNumber(); 
			double iCustomer = nextNumber(); 
			double nCargo = nextNumber(); 
			double timeEnd = nextNumber(); 
			task = new Task(numberOfTask, timeStart, iCustomer, nCargo, timeEnd);
		}
			

		
	}

}
