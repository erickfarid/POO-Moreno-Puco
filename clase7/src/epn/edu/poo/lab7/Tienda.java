package epn.edu.ec.poo.lab7;
import java.util.ArrayList;

public class Tienda {
	

	public Tienda() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Producto p1 = new Producto ("Cuaderno", 1.7);
		Producto p2 = new Producto ("Libro", 1.3);
		Producto p3 = new Producto ("Esfero", 1.5);
		Catalogo catalogo = new Catalogo();
		//Producto[] catalogo = {new Producto("Libro",2.5,6), new Producto("Esfero",0.50,20), new Producto("Borrador",0.20,50)};
		catalogo.agregarProducto(p1);
		catalogo.agregarProducto(p2);
		catalogo.agregarProducto(p3);
		System.out.println(p1); //Lab 4: invoca por defecto a un metodo llamado toString() que hereda de la clase genérica Object
		p1.vender(6);
		System.out.printf("Subtotal: %.2f\n", p1.calcularSubtotal(6));
		System.out.println("Stock actual: "+p1.getStock()); //Res: 4
		
		p1.reponerStock(10);
		System.out.println("Stock actual: "+p1.getStock()); //Res: 10, 14, 
		System.out.println(p1); //nueva impresión del objeto
		System.out.println("Precio unitario: $"+p1.getPrecio());
		//c.vender(12);
		System.out.println("Stock actual: "+p1.getStock()); 
		System.out.println("El producto "+p1.getNombre()+" esta disponible: "+p1.isAvailable());
		catalogo.getStockFromCatalog();
		System.out.println("Stock actual: "+catalogo.getProducto(0).getStock()); 
		System.out.println("Productos creados: "+ Producto.getNumberOfProducts());
		System.out.printf("Total: $ %.2f\n", p1.calcularSubtotal(6)+p1.calcularSubtotal(6)*Producto.IVA);
		
		ProductoPerecible pp = new ProductoPerecible("Yogourt", 0.70, 20, 2);
		Producto pp1 = new ProductoPerecible ("aceite", 2.10, 20, 3);
		System.out.println(pp + " Dias por vencer: "+pp.getDiasPorVencer());
		catalogo.agregarProducto(pp); //Upcasting
		catalogo.agregarProducto(pp1); //Upcasting
		//Imprimir el calculo del subtotal para cada producto asumiendo que se vende 2 unidades por cada uno
		for (Producto p:catalogo.getInventario()) {
			
			
			if(p.getNombre().equals("Cuaderno")) {
				
				System.out.println("Subtotal: $"+p.calcularSubtotal(2)+ " del producto "+p.getNombre());

					
			
			System.out.println("Subtotal: $"+p.calcularSubtotal(2, 0.15)+ " del producto "+p.getNombre());
			System.out.println(p);
		}
	}

}

}