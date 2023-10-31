public class Task {
	private int _timeStart; /* t_z */
	private int _iCustomer; /* z_p */
	private int _nCargo; /* k_p */
	private int _timeEnd; /* t_p */
	private int _id;

	public Task(int id, int timeStart, int iCustomer, int nCargo, int timeEnd) {
		_id = id;
		_timeStart = timeStart;
		_iCustomer = iCustomer;
		_nCargo = nCargo;
		_timeEnd = timeEnd;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", _id, _timeStart, _iCustomer, _nCargo, _timeEnd);
	}

	public int getTimeStart() {
		return _timeStart;
	}
}
