public class Task implements Comparable<Task> {
	public final int timeStart; /* t_z */
	public final int iCustomer; /* z_p */
	public final int cargo; /* k_p */
	public final int timeEnd; /* t_p */
	public final int id;

	private boolean _inProgress = false;

	private int _iStorage;
	private int _process_time;
	private Transport _transport;

	public Task(int id, int timeStart, int iCustomer, int cargo, int timeEnd) {
		this.id = id;
		this.timeStart = timeStart;
		this.iCustomer = iCustomer;
		this.cargo = cargo;
		this.timeEnd = timeEnd;

	}

	public void start(int time) {
		_process_time = time;
		System.out.println(String.format(
				"Cas: %d, Pozadavek: %d, Zakaznik: %d, Pocet pytlu: %d, Deadline: %d",
				_process_time, id, iCustomer, cargo, timeStart + timeEnd));
	}

	public void process(int time, Transport transport, Storage storage, Customer customer, double distance) {
		int time_offset = storage.loadTransport(time, transport, cargo);
		_iStorage = storage.i;
		_process_time = time + time_offset + (int) Math.ceil(distance / transport.type.speed);
		_inProgress = true;
		_transport = transport;
	}

	public void end() {
		_inProgress = false;
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Vylozeno pytlu: %d, Vylozeno v: %d, Casova rezerva: %d",
				_process_time,
				_transport.id,
				iCustomer,
				cargo,
				_process_time,
				timeEnd - _process_time));
	}

	public boolean inProgress() {
		return _inProgress;
	}

	public int compareTo(Task o) {
		return _process_time - o._process_time == 0 ? id - o.id : _process_time - o._process_time;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", id, timeStart, iCustomer, cargo, timeEnd);
	}

}
