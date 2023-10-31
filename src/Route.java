public class Route {
	private int _i;
	private int _j;
	private double _w;

	public Route(int i, int j, double w) {
		_i = i;
		_j = j;
		_w = w;
	}

	public int i() {
		return _i;
	}

	public int j() {
		return _j;
	}

	public double weight() {
		return _w;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %.2f }", _i, _j, _w);
	}
}
