import java.util.Random;

/**
 * Informace o typu transportačního vozidla
 * 
 * @author Tomáš Tobrman, Ondřej Šimek
 */
public class TransportType {
	/** Popisek */
	public final String label;
	/** Minimální rychlost (v_min) */
	public final double speedMin;
	/** Maximální rychlost (v_max) */
	public final double speedMax;
	/** Minimální dosažitelná vzdálenost (d_min) */
	public final double distMin;
	/** Maximální dosažitelná vzdálenost (d_max) */
	public final double distMax;
	/** Čas nutný pro opravy (t_d) */
	public final double timeRepair;
	/** Maximální kapacita (k_d) */
	public final int cargoMax;
	/** Procentuální zastoupení danného typu (p_d) */
	public final double typeAmount;
	/** Identifikační číslo */
	public final int id;
	/** Reálná rychlost */
	public final double speed;
	/** Reálná dosažitelná vzdálenost */
	public final double distance;

	/**
	 * Vytvoří typ transportačního vozidla
	 *
	 * @param id         identifikační číslo
	 * @param label      popisek
	 * @param speedMin   minimální rychlost
	 * @param speedMax   maximální rychlost
	 * @param distMin    minimální dosažitelná vzdálenost
	 * @param distMax    maximální dosažitelná vzdálenost
	 * @param timeRepair čas nutný pro opravy
	 * @param cargoMax   maximální kapacita
	 * @param typeAmount procentuální zastoupení danného typu
	 */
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
