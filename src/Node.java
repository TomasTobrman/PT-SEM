/**
 * Uzel grafu
 *
 * @author Tomáš Tobrman
 */
public class Node {
	/** Index uzlu */
	public final int i;
	/** Horizontální pozice */
	public final double x;
	/** Vertikální pozice */
	public final double y;

	/**
	 * Vytvoří uzel grafu
	 *
	 * @param i index uzlu
	 * @param x horizontální pozice
	 * @param y vertikální pozice
	 */
	public Node(final int i, final double x, final double y) {
		this.i = i;
		this.x = x;
		this.y = y;
	}

	/**
	 * Vzdálenost vzdušnou čarou k dalšímu uzlu (na druhou)
	 *
	 * @param o uzel ke kterému měříme vzdálenost vzdušnou čarou
	 * @return vzdálenost na druhou
	 */
	public double dist_sq(Node o) {
		return ((x - o.x) * (x - o.x) + (y - o.y) * (y - o.y));
	}

	/**
	 * Vzdálenost vzdušnou čarou k dalšímu uzlu
	 *
	 * @param o uzel ke kterému měříme vzdálenost vzdušnou čarou
	 * @return vzdálenost
	 */
	public double dist(Node o) {
		return Math.sqrt(dist_sq(o));
	}

	/**
	 * Naloží transportační vozidlo nákladem
	 * 
	 * @param transport transportační vozidlo
	 * @param cargo     počet jednotek nákladu
	 * @return čas potřebný k naložení
	 */
	public int loadTransport(Transport transport, int cargo) {
		return transport.load(cargo);
	}

	/**
	 * Vyloží náklad z transportačního vozidla
	 * 
	 * @param transport transportační vozidlo
	 * @param cargo     počet jednotek nákladu
	 * @return čas potřebný k vyložení
	 */
	public int unloadTransport(Transport transport, int cargo) {
		return transport.unload(cargo);
	}

	@Override
	public String toString() {
		return String.format("{ %d, %.2f, %.2f }", i, x, y);
	}
}
