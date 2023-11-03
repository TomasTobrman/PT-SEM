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

	public double dist_sq(Node o) {
		return ((_x - o.x()) * (_x - o.x()) + (_y - o.y()) * (_y - o.y()));
	}

	public double dist(Node o) {
		return Math.sqrt(dist_sq(o));
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f }", _i, _x, _y);
	}
}
