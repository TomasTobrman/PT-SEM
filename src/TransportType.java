public class TransportType {
	public final String label;
	public final double speedMin; /* v_min */
	public final double speedMax; /* v_max */
	public final double distMin; /* d_min */
	public final double distMax; /* d_max */
	public final double timeRepair; /* t_d */
	public final int cargoMax; /* k_d */
	public final double typeAmount; /* p_d */
	public final int id;

	public TransportType(int id, String label, double speedMin, double speedMax,
			double distMin, double distMax, double timeRepair,
			int cargoMax, double typeAmount) {
		this.id = id;
		this.label = label;
		this.speedMin = speedMin;
		this.speedMax = speedMax;
		this.distMin = distMin;
		this.distMax = distMax;
		this.timeRepair = timeRepair;
		this.cargoMax = cargoMax;
		this.typeAmount = typeAmount;
	}

	@Override
	public String toString() {
		return String.format("{ %d, \"%s\", %.2f, %.2f, %.2f, %.2f, %.2f, %d, %.2f }",
				this.id, this.label, this.speedMin, this.speedMax,
				this.distMin, this.distMax, this.timeRepair,
				this.cargoMax, this.typeAmount);
	}
}
