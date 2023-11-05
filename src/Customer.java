public class Customer extends Node {
	public Customer(int id, double posx, double posy) {
		super(id, posx, posy);
	}

	public boolean receive_transport(Transport transport) {
		System.out.println(String.format(
				"Cas: %d, Kolecko: %d, Zakaznik: %d, Vylozeno pytlu: %d, Vylozeno v: <t+k*t_n>, Casova rezerva: <t_r>",
				transport.time_of_arival(), transport.id, _i, transport.cargo()));
		return true;
	}
}
