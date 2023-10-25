public class Task {
	private double _timeStart; /* t_z */
	private int _iCustomer; /* z_p */
	private double _nCargo; /* k_p */
	private double _timeEnd; /* t_p */
	private int _id;

	public Task(int id, double timeStart, int iCustomer, double nCargo, double timeEnd) {
		_id = id;
		_timeStart = timeStart;
		_iCustomer = iCustomer;
		_nCargo = nCargo;
		_timeEnd = timeEnd;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %d, %.0f, %.2f }", _id, _timeStart, _iCustomer, _nCargo, _timeEnd);
	}
}
