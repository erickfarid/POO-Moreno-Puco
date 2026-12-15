package epn.edu.poo.lab8;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Tienda {
	

	public Tienda() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Catalogo catalogo = new Catalogo();
		Scanner sc = new  Scanner(System.in);
		
		
		System.out.println("Ingrese el stock");
		
		//EXCEPCION NO VEREFICADA POR DEFECTO. VERIFICADA DE MANERA FORZOSA 		
		try {
			Integer stock = sc.nextInt();
			ProductoFisico p1 = new ProductoFisico ("Cuaderno", 1.7,stock);
			catalogo.agregarProducto(p1);
		}catch(InputMismatchException e) {
			System.out.println("Formato invalido debe ingresar un numero entero");
		}catch(RuntimeException e) {
				System.out.println(e.getMessage());
		}finally {
			sc.close();
		}
		//errores ascendete pq si ponemos alrevez no se ejecuta, el padre ya ejecuto el error no entra al otro catch
		//de momento solo 1 
		//buble infinito? - 
		
		//EXCEPCION VERIFICADA POR DEFECTO
		/*FileReader f = null;
		try {
			f = new FileReader ("datos.csv");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			f.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		
		//toda expecion verifica debe verificaarse por dos metodoa ocn el try/scatch o envolviendola
		
		
		
		ProductoFisico p2 = new ProductoFisico ("Libro", 1.3);
		ProductoFisico p3 = new ProductoFisico ("Esfero", 1.5);
		
		
		
		catalogo.agregarProducto(p2);
		catalogo.agregarProducto(p3);
		ProductoPerecible pp1 = new ProductoPerecible("Yogourt", 0.70, 20, 2);
		Producto pp2 = new ProductoPerecible ("aceite", 2.10, 20, 3);
		ProductoDigital pd1 = new ProductoDigital("tarjeta",4.50,"EPN-2026");
		catalogo.agregarProducto(pp1); //Upcasting
		catalogo.agregarProducto(pp2); //Upcasting
		catalogo.agregarProducto(pd1); //Upcasting
		
		
		//Imprimir el calculo del subtotal para cada producto asumiendo que se vende 2 unidades por cada uno
		for (Producto p:catalogo.getInventario()) {
			try {
				p.vender(2);
				if (p instanceof ProductoFisico) {
					System.out.println("Subtotal: $"+p.calcularSubtotal(2)+ " del producto "+p.getNombre());
				}
				else System.out.println("Subtotal: $"+p.calcularSubtotal(2, 0.15)+ " del producto "+p.getNombre());
				//System.out.println(p);
			}
		}
			} catch (StockInsuficienteException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			

}