public class Transport {
	public final TransportType type;
	public final int id;

	private static int count = 0;

	private int _cargo = 0;
	private double _dist_traveled = 0;
	private int _time_sent = 0;

	private int _from = 0;
	private int _to = 0;

	public Transport(TransportType type) {
		id = ++count;
		this.type = type;
	}

	public int cargo() {
		return _cargo;
	}

	public void cargo(int cargo) {
		if (cargo < 0)
			return;
		_cargo = cargo;
	}

	public void send(int from, int to) {
		_from = from;
		_to = to;
	}

	public boolean move(double distance) {
		if (_dist_traveled + distance > type.distance) {
			return false;
		}

		_dist_traveled += distance;
		return true;
	}

	public double distance_can_go() {
		return type.distance - _dist_traveled;
	}

	public void repair() {
		_dist_traveled = 0;
	}

	@Override
	public String toString() {
		return String.format("{ .type: %s }", type);
	}
}
