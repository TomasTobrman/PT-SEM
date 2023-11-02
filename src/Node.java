public class Node {
	protected int _i;
	protected double _x, _y;

	public Node(int i, double x, double y) {
		_i = i;
		_x = x;
		_y = y;
	}

	public int index() {
		return _i;
	}

	public double x() {
		return _x;
	}

	public double y() {
		return _y;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f }", _i, _x, _y);
	}
}
