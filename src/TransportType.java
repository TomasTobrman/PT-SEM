import java.util.Random;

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
	public final double speed;
	public final double distance;

	public TransportType(
			final int id,
			final String label,
			final double speedMin,
			final double speedMax,
			final double distMin,
			final double distMax,
			final double timeRepair,
			final int cargoMax,
			final double typeAmount) {
		final Random rd = new Random();
		this.id = id;
		this.label = label;
		this.speedMin = speedMin;
		this.speedMax = speedMax;
		this.distMin = distMin;
		this.distMax = distMax;
		this.timeRepair = timeRepair;
		this.cargoMax = cargoMax;
		this.typeAmount = typeAmount;
		this.speed = (rd.nextDouble() * (speedMax - speedMin) + speedMin);
		this.distance = (((distMax + distMin) / 2) + Math.sqrt(-2.0 * Math.log(1.0 - rd.nextDouble()))
				* Math.cos(2 * Math.PI * (1.0 - rd.nextDouble())) * ((distMax - distMin) / 4));
	}

	@Override
	public String toString() {
		return String.format("{ %d, \"%s\", %.2f, %.2f, %.2f, %.2f, %.2f, %d, %.2f }",
				this.id, this.label, this.speedMin, this.speedMax,
				this.distMin, this.distMax, this.timeRepair,
				this.cargoMax, this.typeAmount);
	}
}
