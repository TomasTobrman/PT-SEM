/**
 * Tříra {@link Task} představuje požadavek od zákazníka {@link Customer} o
 * náklad
 * 
 * @author Tomáš Tobrman, Ondřej Šimek
 */
public class Task implements Comparable<Task> {
	/** Počáteční čas ke zpracování požadavku (t_z) */
	public final int timeStart;
	/** Identifikační číslo zákazníka {@link Customer} zadávající požadavek (z_p) */
	public final int iCustomer;
	/** Počet jednotek nákladu (k_p) */
	public final int cargo;
	/** Lhůta pro vykonání požadavku (t_p) */
	public final int timeEnd;
	/** Identifikační číslo požadavku */
	public final int id;

	/** Stav zpracování požadavku */
	private boolean _inProgress = false;

	/** Identifikační číslo skladu {@link Storage}, který bude poskytovat náklad */
	private int _iStorage;
	/** Plánovaný čas zpracování požadavku */
	private int _process_time;
	/** Transportní vozidlo pro vykonání požadavku */
	private Transport _transport;

	/**
	 * Vytvoří instanci požadavku
	 * 
	 * @param id        identifikační číslo požadavku
	 * @param timeStart počáteční čas ke zpracování požadavku
	 * @param iCustomer identifikační číslo zákazníka {@link Customer}
	 * @param cargo     počet jednotek nákladu
	 * @param timeEnd   lhůta pro vykonání požadavku
	 */
	public Task(int id, int timeStart, int iCustomer, int cargo, int timeEnd) {
		this.id = id;
		this.timeStart = timeStart;
		this.iCustomer = iCustomer;
		this.cargo = cargo;
		this.timeEnd = timeEnd;

	}

	/**
	 * Označí požadavek jako připravený ke zpracování
	 *
	 * @param time čas počátku zpracování požadavku
	 */
	public void start(int time) {
		_process_time = time;
		System.out.println(String.format(
				"Cas: %d, Pozadavek: %d, Zakaznik: %d, Pocet pytlu: %d, Deadline: %d",
				_process_time, id, iCustomer, cargo, timeStart + timeEnd));
	}

	/**
	 * Označí požadavek jako vykonávaný
	 *
	 * @param time      čas počátku zpracování požadavku
	 * @param transport transportační vozidlo vykonávající požadavek
	 * @param storage   sklad vykonávající požadavek
	 * @param customer  zákazník podávající požadavek
	 * @param distance  vzdálenost skladu od zákazníka
	 */
	public void process(int time, Transport transport, Storage storage, Customer customer, double distance) {
		int time_offset = storage.loadTransport(time, transport, cargo);
		_iStorage = storage.i;
		_process_time = time + time_offset + (int) Math.ceil(distance / transport.type.speed);
		_inProgress = true;
		_transport = transport;
	}

	/**
	 * Označí požadavek jako vykonaný
	 */
	public void end() {
		_inProgress = false;
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Vylozeno pytlu: %d, Vylozeno v: %d, Casova rezerva: %d",
				_process_time,
				_transport.id,
				iCustomer,
				cargo,
				_process_time,
				timeEnd - _process_time));
	}

	/**
	 * Stav vykonávání požadavku
	 * 
	 * @return true, zda požadavek je vykonávaný,
	 *         false, pokud ještě vykonávaný není
	 */
	public boolean inProgress() {
		return _inProgress;
	}

	public int compareTo(Task o) {
		return _process_time - o._process_time == 0 ? id - o.id : _process_time - o._process_time;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", id, timeStart, iCustomer, cargo, timeEnd);
	}

}
