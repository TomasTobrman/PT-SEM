import java.util.ArrayList;

public class Storage extends Node {
	private double _restockTime; /* t_s */
	private double _loadUnloadTime; /* t_n */
	private double _stock; /* k_s */

	private ArrayList<Transport> _storedTransport;

	public Storage(int id, double posx, double posy, double stock, double restockTime, double loadUnloadTime) {
		super(id, posx, posy);

		_stock = stock;
		_restockTime = restockTime;
		_loadUnloadTime = loadUnloadTime;

		_storedTransport = new ArrayList<Transport>();
	}

	public void send_transport(Transport transport, int cargo, Route[] path) {
		System.out.println("sending transport...");
		if (_stock - cargo < 0) {
			System.out.println("cannot send transport: not enough stock");
			return;
		}
		// TODO: implement
		System.out.println("transport sent");
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f, %.0f, %.2f, %.2f }",
				_i, _x, _y, _stock, _restockTime, _loadUnloadTime);
	}
}
