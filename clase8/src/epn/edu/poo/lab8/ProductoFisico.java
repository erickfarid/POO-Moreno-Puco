package epn.edu.poo.lab8;

import java.util.Locale;

public class ProductoFisico extends Producto {
	//atributos
	private int stock; //primitivos. Valor por defecto: 0 
	
	//constructor por defecto: no tiene paràmetros de entrada
	public ProductoFisico() {
		// TODO Auto-generated constructor stub
		super();
	}
	
	//constructor personalizado con parámetros y cuerpo
	public ProductoFisico(String nombre, double precio, int stock) {
		// TODO Auto-generated constructor stub
		super(nombre,precio);
		if (stock >= 0) {
			throw new IllegalArgumentException("Stock invalido"+stock);
			//hay un return implicito	
			//excepciones no verificadas pues no lo corrigo solo lo aviso
		}
		
		
		this.stock = stock;
		
		
		//Excepciones
		
		
	}
	
	public ProductoFisico(String nombre, double precio){
		this(nombre,precio,0);
	}
	
	@Override
	public boolean vender (int cantidad) throws StockInsuficienteException{
		boolean b = true;
		if(cantidad<0) {
			throw new IllegalArgumentException("Cantidad Invalida: "+cantidad);
			
		}
		if(stock <= cantidad) {
			b = false;
			throw new StockInsuficienteException(this.getNombre(), cantidad, stock);
			
		}
		b = true;
		this.stock-=cantidad;		
				return b;
	}
	
	@Override
	public double calcularSubtotal(int cantidad) {
		return this.getPrecio()*cantidad;
	}
	
	@Override
	public double calcularSubtotal(int cantidad, double dscto) {
		return (this.getPrecio()*cantidad)*(1-dscto);
	}
	
	@Override
	public boolean isAvailable() {
		if (this.stock == 0) {
			return false; //producto agotado
		}
		else return true; //producto con disponibilidad
	}
	
	public boolean reponerStock(int cantidad){
		if (cantidad > 0) {
			this.stock += cantidad;
			return true;
		}
		return false;
	}
	@Override //redefinir el metodo por defecto
	public String toString () {
		return String.format(Locale.US, "%s ($%.2f, stock %d)", this.getNombre(), this.getPrecio(), stock);
	}

	public int getStock() {
		return this.stock;
	}
	
}