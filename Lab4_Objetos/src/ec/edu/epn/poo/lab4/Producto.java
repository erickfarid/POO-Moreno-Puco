package ec.edu.epn.poo.lab4;

public class Producto {
	String nombre;     // atributos: el estado de cada objeto
    double precio;
    int stock;
	public Producto(String nombre, double precio, int stock) {
		super();
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

public boolean vender (int cantidad) {
	if (cantidad>0 && stock > cantidad) {
		this.stock-=cantidad;
		return true;
	}
	return false;

}

}
