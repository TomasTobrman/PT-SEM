public class Customer {
	private double _posx; /* x_z */
	private double _posy; /* y_z */
	private int _id;

	public Customer(int id, double posx, double posy) {
		_id = id;
		_posx = posx;
		_posy = posy;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f }", _id, _posx, _posy);
	}
}
