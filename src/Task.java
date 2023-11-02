public class Task {
	public final int timeStart; /* t_z */
	public final int iCustomer; /* z_p */
	public final int cargo; /* k_p */
	public final int timeEnd; /* t_p */
	public final int id;

	public Task(int id, int timeStart, int iCustomer, int cargo, int timeEnd) {
		this.id = id;
		this.timeStart = timeStart;
		this.iCustomer = iCustomer;
		this.cargo = cargo;
		this.timeEnd = timeEnd;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", id, timeStart, iCustomer, cargo, timeEnd);
	}

}
