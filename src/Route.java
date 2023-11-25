/**
 * Cesta, nebo Hrana, grafu
 * 
 * @author Tomáš Tobrman
 */
public class Route {
	/** Index prvního propojeného uzlu {@link Node} */
	private int _i;
	/** Index druhého propojeného uzlu {@link Node} */
	private int _j;
	/** Délka hrany */
	private double _w;

	/**
	 * Vytvoří cestu mezi uzly i, j
	 * 
	 * @param i index prvního uzlu
	 * @param j index druhého uzlu
	 * @param w délka hrany
	 */
	public Route(int i, int j, double w) {
		_i = i;
		_j = j;
		_w = w;
	}

	/**
	 * Poskytne index prvního propojeného uzlu
	 * 
	 * @return index uzlu
	 */
	public int i() {
		return _i;
	}

	/**
	 * Poskytne index druhého propojeného uzlu
	 * 
	 * @return index uzlu
	 */
	public int j() {
		return _j;
	}

	/**
	 * Poskytne délku hrany mezi uzly i, j
	 * 
	 * @return délka hrany
	 */
	public double weight() {
		return _w;
	}

	@Override
	public String toString() {
		return String.format("{ %d, %d, %.2f }", _i, _j, _w);
	}
}
