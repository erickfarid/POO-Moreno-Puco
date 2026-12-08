package epn.edu.ec.poo.lab5;
import java.util.ArrayList;


public class Tienda {
	

	public Tienda() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Producto p1 = new Producto ("Cuaderno", 1.3);
		Producto p2 = new Producto ("libro", 1.3);
		Producto p3 = new Producto ("esfero", 1.3);
		
		catalogo  catalogo =  new catalogo();
		
		catalogo.agregarProducto(p1);
		catalogo.agregarProducto(p2);
		catalogo.agregarProducto(p3);
		
		
		Producto[] Catalogo = {new Producto("Libro",2.5,6), new Producto("Esfero",0.50,20), new Producto("Borrador",0.20,50)};
		System.out.println(c); //Lab 4: invoca por defecto a un metodo llamado toString() que hereda de la clase genérica Object
		p1.vender(6);
		System.out.printf("Subtotal: %.2f\n", c.calcularSubtotal(6));
		System.out.println("Stock actual: "+c.getStock()); //Res: 4
		
		p1.reponerStock(10);
		System.out.println("Stock actual: "+c.getStock()); //Res: 10, 14, 
		System.out.println(c); //nueva impresión del objeto
		System.out.println("Precio unitario: $"+c.getPrecio());
		//c.vender(12);
		System.out.println("Stock actual: "+c.getStock()); 
		System.out.println("El producto "+c.getNombre()+" esta disponible: "+c.isAvailable());
		
		
		catalogo.getStockFromCatalog();
		System.out.println("Stock actual: "+catalogo[0].getStock()); 
		System.out.println("Productos creados: "+ Producto.getNumberOfProducts());
		System.out.printf("Total: $ %.2f\n", p1.calcularSubtotal(6)+p1.calcularSubtotal(6)*Producto.IVA);
	}

}