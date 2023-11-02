public class Transport {
	public final TransportType type;

	private int _cargo = 0;
	private double _dist_traveled = 0;

	public Transport(TransportType type) {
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

	@Override
	public String toString() {
		return String.format("{ .type: %s }", type);
	}
}
