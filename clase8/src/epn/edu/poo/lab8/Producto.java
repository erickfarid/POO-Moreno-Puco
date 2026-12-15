

package epn.edu.poo.lab8;
import java.util.Locale;

public abstract class Producto {
	//atributos
	private String nombre; //referencia. Valor por defecto: null
	private double precio; //primitivos. Valor por defecto: 0.0
	
	//constructor por defecto: no tiene paràmetros de entrada
	//sirve para que el constructor de la superclase abstract sea llamado desde la subclase
	protected Producto() {
		// TODO Auto-generated constructor stub
	}
	
	//constructor personalizado con parámetros y cuerpo
	protected Producto(String nombre, double precio) {
		// TODO Auto-generated constructor stub
			this.nombre = nombre;
			this.precio = precio;
	}
	
	public abstract boolean vender (int cantidad) throws StockInsuficienteException;
	public abstract double calcularSubtotal(int cantidad);
	public abstract double calcularSubtotal(int cantidad, double dscto);
	public abstract boolean isAvailable();
	
	public double getPrecio() {
		return this.precio;
	}
	public String getNombre() {
		return this.nombre;
	}
	
}
	