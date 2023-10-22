public class Task {
	private double _timeStart; /* t_z */
	private double _iCustomer; /* z_p */
	private double _nCargo; /* k_p */
	private double _timeEnd; /* t_p */

	public Task (double timeStart, double iCustomer, double nCargo, double timeEnd){
		this._timeStart = timeStart;
		this._iCustomer = iCustomer;
		this._nCargo = nCargo;
		this.timeEnd = timeEnd;
	}
}
