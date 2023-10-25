public class TransportType {
	private String _label;
	private double _speedMin; /* v_min */
	private double _speedMax; /* v_max */
	private double _distMin; /* d_min */
	private double _distMax; /* d_max */
	private double _timeRepair; /* t_d */
	private double _cargoMax; /* k_d */
	private double _typeAmount; /* p_d */
	private int _id;

	public TransportType(int id, String label, double speedMin, double speedMax, double distMin, double distMax,
			double timeRepair, double cargoMax, double typeAmount) {
		_id = id;
		_label = label;
		_speedMin = speedMin;
		_speedMax = speedMax;
		_distMin = distMin;
		_distMax = distMax;
		_timeRepair = timeRepair;
		_cargoMax = cargoMax;
		_typeAmount = typeAmount;
	}

	@Override
	public String toString() {
		return String.format("{ %d, \"%s\", %.2f, %.2f, %.2f, %.2f, %.2f, %.0f, %.2f }",
				_id, _label, _speedMin, _speedMax, _distMin, _distMax, _timeRepair, _cargoMax,
				_typeAmount);
	}
}
