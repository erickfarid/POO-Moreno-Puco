package epn.edu.poo.lab8;

import java.util.Locale;

public class ProductoPerecible extends ProductoFisico {
	private int diasParaVencer;
	//Producto por vencer cuando le quedan 5 días
	private static final int DIAS_VENCIMIENTO = 5;
	private static final double DESCUENTO = 0.30;
	
	//constructor por defecto
	public ProductoPerecible() {
		// TODO Auto-generated constructor stub
		//1. Invoco al constructor del padre
		super();
		//2. Luego creo al valor del atributo derivado o propio del hijo
		this.diasParaVencer = 30; //por defecto
	}
	
	//constructor personalizado
	public ProductoPerecible(String nombre, double precio, int stock, int diasPorVencer) {
		// TODO Auto-generated constructor stub
		//1. Invoco al constructor del padre
		super(nombre, precio, stock);
		//2. Luego creo al valor del atributo derivado o propio del hijo
		this.diasParaVencer = diasPorVencer;
	}
	
	public boolean estaPorVencer() {
		/*
		if (diasParaVencer <= DIAS_VENCIMIENTO) {
			return true;
		}
		else return false;
		*/
		return diasParaVencer <= DIAS_VENCIMIENTO;
		
	}
	
	public int getDiasPorVencer() {
		return diasParaVencer;
	}
	
	@Override //redefinir el metodo por defecto
	public String toString () {
		return String.format(Locale.US, "%s ($%.2f, stock %d, dias para vencer %d)", this.getNombre(), this.getPrecio(), this.getStock(),diasParaVencer);
	}
	
	@Override
	public double calcularSubtotal(int cantidad) {
		double subtotal = this.getPrecio()*cantidad;
		System.out.println("Producto Perecible en verificacion...");
		if(estaPorVencer()) {
			System.out.println("Producto en oferta");
			subtotal = subtotal-subtotal*DESCUENTO;
		}
		
		return subtotal;
		
	}
	@Override
	public double calcularSubtotal(int cantidad, double dscto) {
		double subtotal = super.calcularSubtotal(cantidad,dscto);
		System.out.println("Producto Perecible en verificacion...");
		if(estaPorVencer()) {
			System.out.println("Producto en oferta");
			subtotal = subtotal-subtotal*DESCUENTO;
		}
	
		return subtotal;
	}

}