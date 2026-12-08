package epn.edu.poo.lab6;


public class Tienda {
	

	public Tienda() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Producto p1 = new Producto ("Cuaderno", 1.7);
		Producto p2 = new Producto ("libro", 1.3);
		Producto p3 = new Producto ("esfero", 1.5);
		
		catalogo  catalogo =  new catalogo();
		
		catalogo.agregarProducto(p1);
		catalogo.agregarProducto(p2);
		catalogo.agregarProducto(p3);
		
		
		//Producto[] Catalogo = {new Producto("Libro",2.5,6), new Producto("Esfero",0.50,20), new Producto("Borrador",0.20,50)};
		System.out.println(p1); //Lab 4: invoca por defecto a un metodo llamado toString() que hereda de la clase genérica Object
		p1.vender(6);
		System.out.printf("Subtotal: %.2f\n", p1.calcularSubtotal(6));
		System.out.println("Stock actual: "+c.getStock()); //Res: 4
		
		p1.reponerStock(10);
		System.out.println("Stock actual: "+c.getStock()); //Res: 10, 14, 
		System.out.println(c); //nueva impresión del objeto
		System.out.println("Precio unitario: $"+c.getPrecio());
		//c.vender(12);
		System.out.println("Stock actual: "+c.getStock()); 
		System.out.println("El producto "+c.getNombre()+" esta disponible: "+c.isAvailable());
		
		
		catalogo.getStockFromCatalog();
		System.out.println("Stock actual: "+catalogo.getProducto(0).getStock()); 
		System.out.println("Productos creados: "+ Producto.getNumberOfProducts());
		System.out.printf("Total: $ %.2f\n", p1.calcularSubtotal(6)+p1.calcularSubtotal(6)*Producto.IVA);
		
		ProductoPerecible pp = new ProductoPerecible("Yogurt", 0.70 20, 2);
		System.out.println(pp + " Dias por vencer: " +pp.getDiasPorVencer());
		catalogo.agregarProducto(pp); //upcasting conversion de padre a hijo el hijo se convierte padre 
		//imprimir los subtotales para cada producto asumiendo q se venden dos unidades 
		
		
		for(Producto p:catalogo.getInventario()) {
			
			if(p instanceof ProductoPerecible pper){ //
				//downcasting
				//ProductoPerecible pper = (ProductoPerecible)p;
				double subtotal = pper.calcularSubTotalConDescuento(2);
				
			}
			else System.out.println("Subtotal: " +p.calcularSubtotal(2)+"del producto" +p.getNombre());
			
			
		}
		
		
		
	}

}