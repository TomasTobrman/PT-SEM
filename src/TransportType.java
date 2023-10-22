public class TransportType {
	private String _label;
	private double _speedMin; /* v_min */
	private double _speedMax; /* v_max */
	private double _distMin; /* d_min */
	private double _distMax; /* d_max */
	private double _timeRepair; /* t_d */
	private double _cargoMax; /* k_d */
	private double _typeAmount; /* p_d */
	private int _numberOfWheel;

	public TransportType (int numberOfWheel; String label, double speedMin, double speedMax, double distMin, double distMax, double timeRepair, double cargoMax, double typeAmount){
	
		this._numberOfWheel = numberOfWheel;
		this._label = label;
		this._speedMin = speedMin; 
		this._speedMaxv = speedMax; 
		this._distMin = distMin; 
		this._distMax = distMax; 
		this._timeRepair = timeRepair;
		this._cargoMax = cargoMax; 
		this._typeAmount = typeAmount; 
	}
}
