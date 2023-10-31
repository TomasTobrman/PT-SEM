public class Route {
	private int _i;
	private int _j;
	private double _d;

	private double x1;
	private double y1;

	private double x2;
	private double y2;

	public Route(int i, int j) {
		_i = i;
		_j = j;

		x1 = Main.nodes[_i - 1].x();
		y1 = Main.nodes[_i - 1].y();

		x2 = Main.nodes[_j - 1].x();
		y2 = Main.nodes[_j - 1].y();

		_d = (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
	}

	public int i() {
		return _i;
	}

	public int j() {
		return _j;
	}

	public double distance_sq() {
		return _d;
	}

	public double distance() {
		return Math.sqrt(_d);
	}

	@Override
	public String toString() {
		return String.format("{ %d:[%.2f, %.2f], %d:[%.2f, %.2f], %.2f }",
				_i, x1, y1, _j, x2, y2, Math.sqrt(_d));
	}
}
