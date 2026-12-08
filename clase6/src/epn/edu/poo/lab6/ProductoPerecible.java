package epn.edu.poo.lab6;

public class ProductoPerecible extends Producto { 
	private int diasParaVencer;
	//producto esta por vencer cuanto le quedan 5 dias
	private static final int DIAS_VENCIMIENTO = 5;
	
	
	
	
	public ProductoPerecible() {
		// TODO Auto-generated constructor stub
		//1. invoco el constructor del padre
		
		super();
		//2. luego creo el valor del atributo derivado o del hijo
		this.diasParaVencer = 30;
		new ProductoPerecible();
		
		
		public ProductoPerecible(String nombre, double precio, int stock, int diasPorVencer) {
			// TODO Auto-generated constructor stub
			//1. invoco el constructor del padre
			
			super(nombre, precio, stock);
			//2. luego creo el valor del atributo derivado o del hijo
			this.diasParaVencer = 30;
			this.diasParaVencer = diasPorVencer;
			
		
		
	}

	public boolean estaPorVencer() {
		
		/*
		if(diasParaVencer <= DIAS_VENCIMIENTO) {
			return true;
			
			
		}
		else return false;
		*/
		
		return diasParaVencer <= DIAS_VENCIMIENTO; //es lo mismo q el if q esta arriba
	}
	
	
	public int getDiasPorVencer () {
		return diasParaVencer;
		
	}
	
	//si esta por vencer se ofrece  un descuento del 30% (me lo dijo el dueño de la tienda)
	
	public double calcularSubTotalConDescuento(int cantidad) {
		double subtotal = calcularSubtotal(cantidad);
		System.out.println("Producto perecible en verificacion");
		if(diasParaVencer <= DIAS_VENCIMIENTO ) {
			
			System.out.println("Producto en oferta");
			subtotal = subtotal*(1-0.30);
		}
		
		return subtotal;
		
		
	}
	
	
	
	
	
	
	
}
