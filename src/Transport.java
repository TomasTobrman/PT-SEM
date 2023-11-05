public class Transport {
	public final TransportType type;
	public final int id;

	private static int count = 0;

	private int _cargo = 0;
	private double _dist_to_travel = 0;
	private double _dist_traveled_all = 0;
	private double _dist_traveled = 0;

	private int _from = 0;
	private int _to = 0;
	private int _time_sent = 0;

	private int _loadUnloadTime = 0;

	public Transport(TransportType type) {
		id = ++count;
		this.type = type;
	}

	public int cargo() {
		return _cargo;
	}

	public int load(int cargo) {
		if (cargo < 0)
			return 0;
		_cargo += cargo;
		return cargo * _loadUnloadTime;
	}

	public int unload(int cargo) {
		_cargo -= cargo;
		return cargo * _loadUnloadTime;
	}

	public void send(int time, double distance, int loadUnloadTime) {
		_time_sent = time;
		_dist_to_travel = distance;
		_dist_traveled = 0;
		_loadUnloadTime = loadUnloadTime;
	}

	public int time_of_arival() {
		return _time_sent + time_to_destination();
	}

	public int time_to_destination() {
		return (int) Math.ceil(distance_to_destination() / type.speed);
	}

	public double distance_to_destination() {
		return _dist_to_travel - _dist_traveled;
	}

	public boolean move(double distance) {
		if (_dist_traveled_all + distance > type.distance) {
			return false;
		}

		_dist_traveled_all += distance;
		_dist_traveled += distance;
		return true;
	}

	public double distance_can_go() {
		return type.distance - _dist_traveled_all;
	}

	public void repair() {
		_dist_traveled_all = 0;
	}

	@Override
	public String toString() {
		return String.format("{ .type: %s }", type);
	}
}
