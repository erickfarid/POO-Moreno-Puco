package epn.edu.ec.poo.lab5;

public class Tienda {

	public Tienda() {
		// TODO Auto-generated constructor stub
		
	}

	public static void main(String[] args) {
		Producto c = new Producto ("Cuaderno", 1.3);
		Producto[] catalogo = {new Producto ("libro", 2.5,6), new Producto ("esfero", 2.5,6),  
		
		
		
		
		System.out.println(c);
		c.vender(6);
		System.out.printf("Subtotal: %.2f\n", c.calcularsubtotal(6));
		System.out.printf("Stock actual ", +c.getstock());
		
		c.reponerStock(10);
		System.out.printf("Stock actual ", +c.getstock());
		System.out.printf("Stock actual ", +c.getstock());
		System.out.printf(c);
		System.out.printf("precio unitario: $"+c.getprecio());
		//c.vender(12);
		System.out.printf("Stock actual ", +c.getstock());
		System.out.printf("el producto "+c.getnombre()+ " esta dsiponible: "+c.isAvailable());
		c.getStockFromCatalog(catalogo);
		System.out.printf("Stock actual ", +catalog[2]+c.getstock());
		System.out.println("productos creados: " +Producto.getnumberofproducts());
		System.out.println("Total %.2f\n: ", c.calcularSubtotal(6)+c.calcularSubtotal(6)*Producto.IVA);


		
	}
}
