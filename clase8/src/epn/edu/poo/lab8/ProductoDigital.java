package epn.edu.poo.lab8;


public class ProductoDigital extends Producto {
	private String codigoCanje;
	
	public ProductoDigital() {
		// TODO Auto-generated constructor stub
		super();
	}
	
	public ProductoDigital(String nombre, double precio, String codigoCanje) {
		// TODO Auto-generated constructor stub
		super(nombre, precio);
		this.codigoCanje = codigoCanje;
	}
	
	@Override
	public boolean vender (int cantidad) {
		return cantidad>0;
	}
	
	@Override
	public double calcularSubtotal(int cantidad) {
		return this.getPrecio()*cantidad;
	}
	
	@Override
	public double calcularSubtotal(int cantidad, double dscto) {
		return this.getPrecio()*cantidad*(1-dscto);
	}
	
	@Override
	public boolean isAvailable() {
		return true;
	}

}