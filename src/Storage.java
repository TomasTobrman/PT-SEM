import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Uzel skladu
 *
 * @author Tomáš Tobrman, Ondřej Šimek
 */
public class Storage extends Node {
	/** Čas potřebný k naplnění skladu (t_s) */
	public final int restockTime;
	/** Čas potřebný k naložení a vyložení transportačního vozidla (t_n) */
	public final int loadUnloadTime;
	/** Kapacita skladu (k_s) */
	public final int maxStock;

	/** Zásoby skladu */
	private int _stock;
	/** Časovač naplnění skladu */
	private int _timeExtracted = -1;

	/** Skladovaná transportační vozidla */
	private Queue<Transport> _storedTransport;

	/**
	 * Vytvoří uzel typu Sklad
	 *
	 * @param id             index uzlu skladu
	 * @param posx           horizontální pozice
	 * @param posy           vertikální pozice
	 * @param stock          zásoby skladu
	 * @param restockTime    čas potřebný k naplnění skladu
	 * @param loadUnloadTime čas potřebný k naložení a vyložení nákladu
	 */
	public Storage(final int id,
			final double posx,
			final double posy,
			int stock,
			final int restockTime,
			final int loadUnloadTime) {
		super(id, posx, posy);

		maxStock = stock;
		_stock = stock;
		this.restockTime = restockTime;
		this.loadUnloadTime = loadUnloadTime;

		_storedTransport = new PriorityQueue<Transport>(
				(a, b) -> (int) ((int) (b.distance_can_go() - a.distance_can_go())));
	}

	/**
	 * Naloží transportační vozidlo nákladem
	 * 
	 * @param time      čas naložení nákladu
	 * @param transport transportační vozidlo
	 * @param cargo     počet jednotek nákladu
	 * @return čas potřebný k naložení nákladu
	 */
	public int loadTransport(int time, Transport transport, int cargo) {
		if (_timeExtracted == -1) {
			_timeExtracted = time;
		} else {
			if (time >= _timeExtracted + restockTime) {
				_stock = maxStock;
				_timeExtracted = -1;
			} else if (_stock < cargo) {
				return -(_timeExtracted - time + restockTime);
			}
		}

		transport.loadUnloadTime = loadUnloadTime;
		int time_offset = super.loadTransport(transport, cargo);
		_stock -= cargo;

		return time_offset;
	}

	/**
	 * Poskytne uskladněné transportační vozidlo
	 *
	 * @param distance vzdálenost, kterou musí vozidlo být schopno překonat
	 * @return {@link Transport} ze skladu,
	 *         null, pokud vozidlo nedokáže překonat vzdálenost, nebo žádné vozidlo
	 *         není ve skladu
	 */
	public Transport getStoredTransport(double distance) {
		if (_storedTransport.isEmpty())
			return null;
		return _storedTransport.peek().distance_can_go() >= distance ? _storedTransport.poll() : null;
	}

	/**
	 * Uskladní transportační vozidlo do skladu
	 * 
	 * @param t transportační vozidlo {@link Transport}
	 */
	public void storeTransport(Transport t) {
		_storedTransport.offer(t);
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f, %.0f, %.2f, %.2f }",
				i, x, y, _stock, restockTime, loadUnloadTime);
	}
}
