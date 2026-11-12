package epn.edu.ec.poo.lab5;

public class Producto {
	String nombre;     // atributos: el estado de cada objeto
    double precio;
    int stock;
	public Producto(String nombre, double precio, int stock) {
		super();
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		private static int creados=0;//variable tipo global de constructores creados
		public static final double IVA = 0.15;
	}
	public Producto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;  //un constructor puede llamar  a otro 
		this.stock = 10;
		creados++;
	}

public boolean vender (int cantidad) {
	if (cantidad>0 && stock > cantidad) {
		this.stock-=cantidad;
		return true;
	}
	return false;

}
public double calcularSubtotal (int cantidad) {
	return precio*cantidad;

}
public boolean reponerStock(int cantidad) {
	if (cantidad > 0 ) {
		this.stock += cantidad;
		return true;
	}
	return false;
}
public String toString () {
	return String.format(Locale.US );
}


public int getStock(){
	return this.stock;
}




public  void getStockFromCatalog(Producto[] catalog){
	
	for (Producto p:catalog) {
		System.out.println("Producto: "+p.nombre+"tiene "+p.stock+"unidades disponibles" );
		
		
		
		
	}public static  int getnumberofproducts() {
		return creados;
	}



}




