/**
 * Transportační vozidlo
 * 
 * @author Tomáš Tobrman
 */
public class Transport {
	/** Typ vozidla */
	public final TransportType type;
	/** Identifikační číslo vozidla */
	public final int id;

	/** Celkový počet vytvořených vozidel */
	private static int count = 0;

	/** Čas nutný pro naložení a vyložení jednotky nákladu */
	public int loadUnloadTime = 0;

	/** Počet jednotek naloženého nákladu */
	private int _cargo = 0;
	/** Vzdálenost, kterou musí vozidlo překonat */
	private double _dist_to_travel = 0;
	/** Vzdálenost, kterou vozidlo ujelo za svou existenci */
	private double _dist_traveled_all = 0;
	/** Vzdálenost, kterou vozidlo ujelo na vykonávané cestě */
	private double _dist_traveled = 0;

	/** Index uzlu, ze kterého vozidlo jede */
	private int _from = 0;
	/** Index uzlu, do kterého vozidlo jede */
	private int _to = 0;
	/** Čas vyslání vozidla */
	private int _time_sent = 0;

	/**
	 * Vytvoří transportační vozidlo
	 * 
	 * @param type typ tranportačního vozidla
	 */
	public Transport(TransportType type) {
		id = ++count;
		this.type = type;
	}

	/**
	 * Převážený náklad
	 * 
	 * @return počet jednotek převáženého nákladu
	 */
	public int cargo() {
		return _cargo;
	}

	/**
	 * Naloží náklad na vozidlo
	 * 
	 * @param cargo počet jednotek nákladu k naložení
	 * @return čas potřebný pro naložení nákladu,
	 *         -1 jako chybný stav
	 */
	public int load(int cargo) {
		if (cargo < 0 || cargo > type.cargoMax)
			return -1;
		_cargo += cargo;
		return cargo * loadUnloadTime;
	}

	/**
	 * Vyloží náklad z vozidla
	 * 
	 * @param cargo počet jednotek nákladu k vyložení
	 * @return čas potřebný pro vyložení nákladu,
	 *         -1 jako chybný stav
	 */
	public int unload(int cargo) {
		if (cargo > _cargo)
			return -1;
		_cargo -= cargo;
		return cargo * loadUnloadTime;
	}

	/**
	 * Vyslání vozidla znovu
	 * 
	 * @param time     čas vyslání vozidla
	 * @param distance vzdálenost destinace
	 */
	public void send(int time, double distance) {
		send(time, distance, loadUnloadTime);
	}

	/**
	 * Vyslání vozidla
	 * 
	 * @param time           čas vyslání vozidla
	 * @param distance       vzdálenost destinace
	 * @param loadUnloadTime čas potřebný pro naložení a vyložení jednotky nákladu
	 */
	public void send(int time, double distance, int loadUnloadTime) {
		_time_sent = time;
		_dist_to_travel = distance;
		_dist_traveled = 0;
		this.loadUnloadTime = loadUnloadTime;
	}

	/**
	 * Předpokládaný čas příjezdu
	 * 
	 * @return čas příjezdu
	 */
	public int time_of_arival() {
		return _time_sent + time_to_destination();
	}

	/**
	 * Předpokládaná doba k příjezdu do destinace
	 * 
	 * @return doba k příjezdu
	 */
	public int time_to_destination() {
		return (int) Math.ceil(distance_to_destination() / type.speed);
	}

	/**
	 * Vzdálenost k destinaci
	 * 
	 * @return vzdálenost
	 */
	public double distance_to_destination() {
		return _dist_to_travel - _dist_traveled;
	}

	/**
	 * Posune vozidlo o vzdálenost
	 *
	 * @param distance vzdálenost k posunutí
	 * @return true, pokud se vzdálenost povedlo překonat,
	 *         jinak false
	 */
	public boolean move(double distance) {
		if (_dist_traveled_all + distance > type.distance) {
			return false;
		}

		_dist_traveled_all += distance;
		_dist_traveled += distance;
		return true;
	}

	/**
	 * Jak daleko dokáže vozidlo ještě jet
	 * 
	 * @return vzdálenost
	 */
	public double distance_can_go() {
		return type.distance - _dist_traveled_all;
	}

	/**
	 * Opraví vozidlo
	 */
	public void repair() {
		_dist_traveled_all = 0;
	}

	@Override
	public String toString() {
		return String.format("{ .type: %s }", type);
	}
}
