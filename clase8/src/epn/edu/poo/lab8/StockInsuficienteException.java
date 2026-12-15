package epn.edu.poo.lab8;

public class StockInsuficienteException extends Exception {
	
	private final int solicitado;
	private final int disponible;
	

	public StockInsuficienteException(String nombre, int solicitado, int disponible) {
		// TODO Auto-generated constructor stub
		super("stock insuficinete de "+nombre+"pidio "+solicitado+" disponible: "+disponible);
		this.solicitado = solicitado;
		this.disponible = disponible;
	}
	

	public int getSolicitada() {
		return solicitado;
	}


	public int getDisponible() {
		return disponible;
	}
	
}
