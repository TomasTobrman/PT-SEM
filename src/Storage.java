public class Storage {
	private double _restockTime; /* t_s */
	private double _loadUnloadTime; /* t_n */
	private double _posx; /* x_s */
	private double _posy; /* y_s */
	private double _stock; /* k_s */
	private int _id;

	public Storage(int id, double posx, double posy, double stock, double restockTime, double loadUnloadTime) {
		_id = id;
		_posx = posx;
		_posy = posy;
		_stock = stock;
		_restockTime = restockTime;
		_loadUnloadTime = loadUnloadTime;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f, %.0f, %.2f, %.2f }",
				_id, _posx, _posy, _stock, _restockTime, _loadUnloadTime);
	}
}
