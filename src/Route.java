public class Route {
	private int _i;
	private int _j;

	public Route(int i, int j) {
		_i = i;
		_j = j;
	}

	public int get_i() {
		return _i;
	}

	public int get_j() {
		return _j;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d }", _i, _j);
	}
}
