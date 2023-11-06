/**
 * Tříra {@link Task} představuje požadavek od zákazníka {@link Customer} o
 * náklad
 * 
 * @author Tomáš Tobrman, Ondřej Šimek
 */
public class Task implements Comparable<Task> {

	/** Stav požadavku */
	public enum State {
		/** Požadavek nezažal být zpracován */
		NOT_STARTED,
		/** Požadavek čeká na vyslání */
		WAITING,
		/** Požadavek je zpracováván */
		IN_PROGRESS,
		/** Požadavek vrací vozidlo na sklad */
		RETURNING,
		/** Požadavek je zpracován */
		DONE
	};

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

	/** Stav požadavku */
	private State _state = State.NOT_STARTED;

	/** Identifikační číslo skladu {@link Storage}, který bude poskytovat náklad */
	private int _iStorage;
	/** Plánovaný čas zpracování požadavku */
	private int _process_time;
	/** Transportní vozidlo pro vykonání požadavku */
	private Transport _transport;
	/** Vzdálenost skladu a zákazníka */
	private double _distance;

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
		_state = State.NOT_STARTED;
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
		_state = State.WAITING;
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
		_distance = distance;
		_transport = transport;
		_state = State.IN_PROGRESS;
	}

	/**
	 * Označí požadavek jako vykonaný
	 *
	 * @param time čas příjmutí požadavku zákazníkem
	 */
	public void recieved(int time) {
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Vylozeno pytlu: %d, Vylozeno v: %d, Casova rezerva: %d",
				time,
				_transport.id,
				iCustomer,
				_transport.cargo(),
				_process_time,
				timeEnd - _process_time));
		_transport.send(time, _distance);
		_process_time = _transport.time_of_arival();
		_state = State.RETURNING;
	}

	/**
	 * Ukončení požadavku
	 * 
	 * @param time čas dokončení požadavku
	 * @return využité transportační vozidlo
	 */
	public Transport returned(int time) {
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Navrat do skladu: %d",
				time,
				_transport.id,
				_iStorage));
		_state = State.DONE;
		return _transport;
	}

	/**
	 * Stav požadavku
	 * 
	 * @return stav požadavku
	 */
	public State state() {
		return _state;
	}

	/**
	 * Poskytne využité vozidlo
	 * 
	 * @return využité transportační vozidlo
	 */
	public Transport transport() {
		return _transport;
	}

	/**
	 * Poskytne čas, ve který je požadavek spracováván
	 * 
	 * @return čas spracovávání
	 */
	public int time() {
		return _process_time;
	}

	/**
	 * Poskytne index skladu, ze kterého byl požadavek vyslán
	 * 
	 * @return index skladu
	 */
	public int iStorage() {
		return _iStorage;
	}

	public int compareTo(Task o) {
		return _process_time - o._process_time == 0 ? id - o.id : _process_time - o._process_time;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %d, %d, %d }", id, timeStart, iCustomer, cargo, timeEnd);
	}

}
