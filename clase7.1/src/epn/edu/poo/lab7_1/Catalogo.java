package epn.edu.poo.lab7_1;

import java.util.ArrayList;


public class Catalogo {
	//private ArrayList<Producto> inventario  = new ArrayList<Producto>(100);  // con private lo encapsulamos longitud variable no es necesario declarar la longitud del arraid pero si es recomendable
	private ArrayList<Producto> inventario;
	
	public Catalogo() {
		// TODO Auto-generated constructor stub
		inventario  = new ArrayList<Producto>(100); 
	}

	public void agregarProducto(Producto p) {
		
		this.inventario.add(p);
		
	}
	
	public void getStockFromCatalog() {
		for (Producto p:inventario) {
			System.out.println("Producto: "+p.getNombre()+" tiene "+p.getStock()+" unidades disponibles");
		}
	}
	
	public Producto getProducto(int index) {
		
		 Producto p = inventario.get(index);
		return p;
	}
	
	public ArrayList<Producto> getInventario(){
		return inventario;
		
		
		
		
		
	}
}
