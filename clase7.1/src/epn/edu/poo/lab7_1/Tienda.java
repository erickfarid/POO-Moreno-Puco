package epn.edu.poo.lab7_1;
import java.util.ArrayList;

public class Tienda {
	

	public Tienda() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ProductoFisico p1 = new ProductoFisico ("Cuaderno", 1.7);
		ProductoFisico p2 = new ProductoFisico ("Libro", 1.3);
		ProductoFisico p3 = new ProductoFisico ("Esfero", 1.5);
		Catalogo catalogo = new Catalogo();
		//Producto[] catalogo = {new Producto("Libro",2.5,6), new Producto("Esfero",0.50,20), new Producto("Borrador",0.20,50)};
		catalogo.agregarProducto(p1);
		catalogo.agregarProducto(p2);
		catalogo.agregarProducto(p3);
		
		ProductoPerecible pp1 = new ProductoPerecible("Yogourt", 0.70, 20, 2);
		Producto pp2 = new ProductoPerecible ("aceite", 2.10, 20, 3);
		ProductoDigital pd1 = new ProductoPerecible ("trajeta", 4.50, "EPN-2026");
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