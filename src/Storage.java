import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Storage extends Node {
	public final int restockTime; /* t_s */
	public final int loadUnloadTime; /* t_n */

	private int _stock; /* k_s */

	private Queue<Transport> _storedTransport;

	public Storage(final int id,
			final double posx,
			final double posy,
			int stock,
			final int restockTime,
			final int loadUnloadTime) {
		super(id, posx, posy);

		_stock = stock;
		this.restockTime = restockTime;
		this.loadUnloadTime = loadUnloadTime;

		_storedTransport = new PriorityQueue<Transport>(
				(a, b) -> (int) ((int) (b.distance_can_go() - a.distance_can_go())));
	}

	public int loadTransport(int time, Transport transport, int cargo) {
		int time_offset = super.loadTransport(transport, cargo);

		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Sklad: %d, Nalozeno pytlu: %d, Odjezd v: %d",
				time, transport.id, i, cargo, time + time_offset));

		return time_offset;
	}

	public Transport getStoredTransport(double distance) {
		if (_storedTransport.isEmpty())
			return null;
		return _storedTransport.peek().distance_can_go() >= distance ? _storedTransport.poll() : null;
	}

	public void storeTransport(Transport t) {
		_storedTransport.offer(t);
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f, %.0f, %.2f, %.2f }",
				i, x, y, _stock, restockTime, loadUnloadTime);
	}
}
