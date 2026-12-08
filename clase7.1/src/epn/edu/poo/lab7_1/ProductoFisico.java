package epn.edu.poo.lab7_1;

public class ProductoFisico {

	public ProductoFisico() {
		// TODO Auto-generated constructor stub
	}

}
public boolean vender (int cantidad) {
	if (cantidad>0 && stock >= cantidad) {
		this.stock-=cantidad;
		return true;
	}
	return false;
}
//metodo calcularSubtotal
public double calcularSubtotal(int cantidad) {
	return precio*cantidad;
}


//activar el dscto por temporada navideña 
public double calcularSubtotal(int cantidad, double dscto) {
	return (precio*cantidad)*(11-dscto);
	
	
	public int getStock() {
		return this.stock;
	}