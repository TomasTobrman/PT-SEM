public class Task {
	private int _timeStart; /* t_z */
	private int _iCustomer; /* z_p */
	private int _cargo; /* k_p */
	private int _timeEnd; /* t_p */
	private int _id;

	public Task(int id, int timeStart, int iCustomer, int cargo, int timeEnd) {
		_id = id;
		_timeStart = timeStart;
		_iCustomer = iCustomer;
		_cargo = cargo;
		_timeEnd = timeEnd;
	}

	public void process() {
	}

	public int getTimeStart() {
		return _timeStart;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", _id, _timeStart, _iCustomer, _cargo, _timeEnd);
	}

}
