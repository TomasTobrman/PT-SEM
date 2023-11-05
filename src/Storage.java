import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Storage extends Node {
	private int _restockTime; /* t_s */
	private int _loadUnloadTime; /* t_n */
	private int _stock; /* k_s */

	private Queue<Transport> _storedTransport;

	public Storage(int id, double posx, double posy, int stock, int restockTime, int loadUnloadTime) {
		super(id, posx, posy);

		_stock = stock;
		_restockTime = restockTime;
		_loadUnloadTime = loadUnloadTime;

		// TODO: implement comparator
		_storedTransport = new PriorityQueue<Transport>((a, b) -> (int) (0));
	}

	public Transport get_stored_transport(double distance) {
		if (_storedTransport.isEmpty())
			return null;

		// check if transport can make the distance
		// ? return transport in queue
		// : return null
		return _storedTransport.poll();
	}

	public void return_transport(Transport t) {
		_storedTransport.offer(t);
	}

	// TODO: implement
	public boolean send_transport(int time, Transport transport, int cargo, int from, int to, double distance) {
		int time_offset = _loadUnloadTime * cargo;

		if (_stock - cargo < 0) {
			time_offset += _restockTime;
		}

		System.out.println(String.format("Cas: %d, Kolecko: %d, Sklad: %d, Nalozeno pytlu: %d, Odjezd v: %d",
				time, transport.id, _i, cargo, time + time_offset));

		_stock -= cargo;
		transport.cargo(cargo);

		transport.send(time + time_offset, from, to, distance);

		return true;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f, %.0f, %.2f, %.2f }",
				_i, _x, _y, _stock, _restockTime, _loadUnloadTime);
	}
}
