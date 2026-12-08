

package epn.edu.poo.lab7_1;
import java.util.Locale;

public abstract class Producto {
	//atributos
	private String nombre; //referencia. Valor por defecto: null
	private double precio; //primitivos. Valor por defecto: 0.0
	
	
	
	
	//constructor por defecto: no tiene paràmetros de entrada
	
	protected Producto() {
		// TODO Auto-generated constructor stub
		
	}
	
	//constructor personalizado con parámetros y cuerpo
	protected Producto(String nombre, double precio) {
		// TODO Auto-generated constructor stub
		
			this.nombre = nombre;
		
			this.precio = precio;
			
		
		//Excepciones
	}
	

	//metodo vender
	
	
	public abstract  boolean vender (int cantidad);

	//metodo calcularSubtotal
	public abstract double calcularSubtotal(int cantidad);
	
	
	//activar el dscto por temporada navideña 
	public double calcularSubtotal(int cantidad, double dscto) {
		return (precio*cantidad)*(11-dscto);
		
		
		
	}
	
	
	
	
	
	
	public abstract boolean isAvailable();

	
	public double getPrecio() {
		return this.precio;
	}

	
	public String getNombre() {
		return this.nombre;
	}
}

	