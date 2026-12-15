package epn.edu.poo.lab8;

import java.util.ArrayList;

public class Catalogo {
	//private ArrayList<Producto> inventario = new ArrayList<Producto>(100); //longitud variable. No es mandatorio declarar la longitud del Array pero si es recomendable. Opcion 1
	private ArrayList<Producto> inventario; //de tamaño variable
	//constructor por defecto
	public Catalogo() {
		// TODO Auto-generated constructor stub
		inventario = new ArrayList<Producto>(100); //longitud variable. No es mandatorio declarar la longitud del Array pero si es recomendable. Opcion 2
		
	}

	public void agregarProducto (Producto p) {
		this.inventario.add(p);
	}
	
	public void getStockFromCatalog() {
		for (Producto p:inventario) {
			System.out.println("Producto: "+p.getNombre());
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
