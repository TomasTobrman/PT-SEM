public class Task {
	private double _timeStart; /* t_z */
	private double _iCustomer; /* z_p */
	private double _nCargo; /* k_p */
	private double _timeEnd; /* t_p */
	private int _numberOfTask;

	public Task (int numberOfTask, double timeStart, double iCustomer, double nCargo, double timeEnd){
		this._numberOfTask = numberOfTask;
		this._timeStart = timeStart;
		this._iCustomer = iCustomer;
		this._nCargo = nCargo;
		this._timeEnd = timeEnd;
	}
}
