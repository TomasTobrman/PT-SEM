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
	public final double speed (){
		Random rd = new Random();
		return (rd.nextDouble()*(speedMax-speedMin)+speedMin);
	}
	
	public final double distance(){
		Random rd = new Random();
        double rd1 = 1.0 - rd.nextDouble(); 
        double rd2 = 1.0 - rd.nextDouble(); 
		double param = Math.sqrt(-2.0 * Math.log(rd1)) * Math.cos(2 * Math.PI * rd2);
		return (((distMax+distMin)/2) + param *((distMax-distMin)/4));
	} 

	@Override
	public String toString() {
		return String.format("{ %d, \"%s\", %.2f, %.2f, %.2f, %.2f, %.2f, %d, %.2f }",
				this.id, this.label, this.speedMin, this.speedMax,
				this.distMin, this.distMax, this.timeRepair,
				this.cargoMax, this.typeAmount);
	}
}
