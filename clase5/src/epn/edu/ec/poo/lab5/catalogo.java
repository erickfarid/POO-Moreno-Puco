package epn.edu.ec.poo.lab5;
import java.util.ArrayList;


public class catalogo {
	private ArrayList<Producto> inventario  = new ArrayList<Producto>(100);  // con private lo encapsulamos longitud variable no es necesario declarar la longitud del arraid pero si es recomendable
	
	
	public catalogo() {
		// TODO Auto-generated constructor stub
		inventario  = new ArrayList<Producto>(100); 
	}

	public void agregarProducto(Producto p) {
		
		this.inventario.add(p);
		
	}
	
	public void getStockFromCatalog() {
		for (Producto p:inventario) {
			System.out.println("Producto: "+p.getNombre()+" tiene "+p.stock+" unidades disponibles");
		}
	}
	
	public Producto getProducto(int index) {
		
		 Producto p = inventario.get(index);
		return p;
	}
	
	
}
