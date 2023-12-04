import java.util.Stack;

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
		/** Požadavek projíždí kolem jiného zákazníka */
		PASSING,
		/** Požadavek je zpracováván */
		IN_PROGRESS,
		/** Požadavek vrací vozidlo na sklad */
		RETURNING,
		/** Požadavek je zpracován */
		DONE,
		/** Požadavek byl zakončen neúspěšně */
		FAILED,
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
	/** Indexy zákazníků po cestě do cíle */
	private Stack _path;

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
	 * @param path      cesta k zákazníkovi
	 * @param graph     graf mapy pro výpočet vzdálenosti
	 */
	public void process(int time, Transport transport, Storage storage, Customer customer, double distance,
			Stack<Integer> path, Graph graph) {
		int time_offset = storage.loadTransport(time, transport, cargo);

		if (time_offset < 0) {
			storage.unloadTransport(transport, cargo);
			_state = State.WAITING;
			_process_time = time + (-time_offset);
			return;
		}

		_iStorage = storage.i;
		_process_time = time + time_offset + (int) Math.ceil(distance / transport.type.speed);
		_distance = distance;
		_transport = transport;
		_state = State.IN_PROGRESS;
		_path = path;

		if (_transport.distanceCanGo() < _distance) {
			_state = State.WAITING;
			_process_time = time + _transport.repair();
			System.out.println(String.format(
					"Cas: %d, Kolecko: %d, Zakaznik: %d, %s kolecko vyzaduje udrzbu, Pokracovani mozne v: %d",
					time, _transport.id, iCustomer, _transport.type.label, _process_time));
			return;
		}

		if (_process_time + ((int) Math.ceil(distance / transport.type.speed)) > timeEnd) {
			failed();
		}

		_transport.send(time, _distance, storage.loadUnloadTime);
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Sklad: %d, Nalozeno pytlu: %d, Odjezd v: %d",
				time, transport.id, storage.i, cargo, time + time_offset));

		_transport.move(_distance);

		if (_path.empty())
			return;

		double[] peekPath = graph.dijkstra(_iStorage, (Integer) _path.peek());
		_process_time = time + time_offset
				+ (int) Math.ceil(peekPath[peekPath.length - 1] / transport.type.speed);
		_state = State.PASSING;
		return;
	}

	public void failed() {
		_state = State.FAILED;
		_process_time = timeEnd;
	}

	/**
	 * Projíždí kolem cizího zákazníka
	 *
	 * @param time  čas projetí kolem zákazníka
	 * @param graph graf mapy pro výpočet vzdálenosti
	 */
	public void passing(int time, Graph graph) {
		if (_path.empty())
			return;

		// if there is only one more peeking customer, change state to IN_PROGRESS
		if (_path.size() == 1) {
			double[] peekPath = graph.dijkstra((Integer) _path.pop(), iCustomer);
			_process_time = time + (int) Math.ceil(peekPath[peekPath.length - 1] / _transport.type.speed);
			_state = State.IN_PROGRESS;
			return;
		}

		// get peeking customer index
		Integer peekCustomer = (Integer) _path.pop();

		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Kuk na %s kolecko",
				time, _transport.id, peekCustomer - Main.nStorage, _transport.type.label));

		// calculate new distance and process time
		double[] peekPath = graph.dijkstra(peekCustomer, (Integer) _path.peek());
		_process_time = time + (int) Math.ceil(peekPath[peekPath.length - 1] / _transport.type.speed);
		_state = State.PASSING;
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
				cargo,
				_process_time,
				timeEnd - _process_time));
		_transport.send(time, _distance);
		_process_time = _transport.timeOfArival();
		_state = State.RETURNING;
		_transport.move(_distance);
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
