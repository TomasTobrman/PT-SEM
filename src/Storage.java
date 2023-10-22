public class Storage {
	private double _restockTime; /* t_s */
	private double _loadUnloadTime; /* t_n */
	private double _posx; /* x_s */
	private double _posy; /* y_s */
	private double _stock; /* k_s */
	private int _numberOfStorage;

	public Storage (int numberOfStorage, double posx, double posy, double stock, double restockTime, double loadUnloadTime ) {
		
		this._numberOfStorage = numberOfStorage;
		this._posx = posx; 
		this._posy = posy;
		this._stock = stock; 
		this._restockTime = restockTime; 
		this._loadUnloadTime = loadUnloadTime; 
	
	}
}
