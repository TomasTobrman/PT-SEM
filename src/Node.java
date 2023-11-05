public class Node {
	public final int i;
	public final double x, y;

	public Node(final int i, final double x, final double y) {
		this.i = i;
		this.x = x;
		this.y = y;
	}

	public double dist_sq(Node o) {
		return ((x - o.x) * (x - o.x) + (y - o.y) * (y - o.y));
	}

	public double dist(Node o) {
		return Math.sqrt(dist_sq(o));
	}

	public int loadTransport(Transport transport, int cargo) {
		return transport.load(cargo);
	}

	public int unloadTransport(Transport transport, int cargo) {
		return transport.unload(cargo);
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f }", i, x, y);
	}
}
