/**
 * Uzel zákazníka
 *
 * @author Tomáš Tobrman
 */
public class Customer extends Node {
	/**
	 * Vytvoří uzel typu zákazník
	 *
	 * @param id   index uzlu
	 * @param posx horizontální pozice
	 * @param posy vertikální pozice
	 */
	public Customer(int id, double posx, double posy) {
		super(id, posx, posy);
	}

	/**
	 * Přijme příchozí transportační vozidlo
	 * 
	 * @deprecated
	 * @param transport transportační vozidlo
	 * @return zda bylo vozidlo řádně přijato
	 */
	@Deprecated
	public boolean receive_transport(Transport transport) {
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Vylozeno pytlu: %d, Vylozeno v: <t+k*t_n>, Casova rezerva: <t_r>",
				transport.time_of_arival(), transport.id, i, transport.cargo()));
		return true;
	}
}
