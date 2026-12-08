package ec.edu.epn.poo.eb1;

public class ProductoMayoreo extends Producto {
	public static final int UNIDADES_POR_DEFECTO = 12;
	public static final double 	DESCUENTO_POR_DEFECTO = 0.1;
	public static final double DESCUENTO_MIN = 0.05;
	public static final double DESCUENTO_MAX = 0.30;
	
    private int unidadesMayoreo ; 
    private double descuentoMayoreo ; 
 
	public ProductoMayoreo(String nombre, double precio, int stock, int unidadesMayoreo, double descuentoMayoreo) {
		// TODO Auto-generated constructor stub
		super(nombre, precio, stock);
		this.descuentoMayoreo = descuentoMayoreo; 
		this.unidadesMayoreo = unidadesMayoreo; 
		
	}
	public ProductoMayoreo(String nombre, double precio, int stock) {
		super(nombre, precio, stock);
	}
	public int getUnidadesMayoreo() {
		return unidadesMayoreo;
	}
	public double getDescuentoMayoreo() {
		return descuentoMayoreo;
	}
	
	public boolean aplicaMayoreo(int cantidad) {
		if (cantidad >= unidadesMayoreo) {
			return true; 
		}
		else return false; 
	}
	public double calcularImporte (int cantidad) {
		double subtotal; 
		subtotal = calcularSubtotal(cantidad); 
		if(cantidad >= unidadesMayoreo) {
		}
		return subtotal -  descuentoMayoreo;
	}
	
	
	
	
	package ec.edu.epn.poo.eb1b;

	import java.util.ArrayList;
	import java.util.Locale;
	import java.util.Scanner;

	/**
	 * Examen Bimestral I · Programación Avanzada (ITID433) · EPN
	 * Caja del bar. Ya están escritos el catálogo y los métodos
	 * auxiliares de impresión y lectura. Complete main (TODO 4 a 8).
	 * Esta clase compila cuando ProductoOferta tenga las firmas del diagrama.
	 */
	public class CajaBar {
	    private static final double TARIFA_IVA = 0.15;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        sc.useLocale(Locale.US);

	        // Catálogo (dado)
	        ArrayList<ProductoOferta> catalogo = new ArrayList<>();
	        catalogo.add(new ProductoOferta("Galletas", 0.60, 50));       // oferta por defecto (3x2)
	        catalogo.add(new ProductoOferta("Jugo", 1.10, 30, 4, 3));
	        catalogo.add(new ProductoOferta("Chocolate", 0.90, 10, 2, 1));
	        catalogo.add(new ProductoOferta("Agua", 0.50, 60, 6, 5));

	        // Unidades pedidas de cada producto, alineadas por índice con el catálogo
	        int[] unidades = new int[catalogo.size()];
	        int opcion;

	        // TODO 4 · Menú: repita con do-while hasta que se elija 0. En cada vuelta
	        //          llame a mostrarMenu(), lea la opción y atiéndala con un switch:
	        //          1, 2, 3, 4, 0 (mensaje "Gracias por su compra.") y default
	        //          (mensaje "Opción inválida.").
	        do {
	            mostrarMenu();
	            opcion = sc.nextInt();

	            switch (opcion) {
	                case 1:
	                    // TODO 5 · Opción 1: imprimirEncabezadoCatalogo() y una línea por producto
	                    //          con imprimirProductoCatalogo(...).
	                    imprimirEncabezadoCatalogo();
	                    for (int i = 0; i < catalogo.size(); i++) {
	                        imprimirProductoCatalogo(i + 1, catalogo.get(i));
	                    }
	                    break;

	                case 2: {
	                    // TODO 6 · Opción 2: código con leerCodigo(...), cantidad con el Scanner y
	                    //          venta con vender(). Si se vendió, acumule en unidades y muestre
	                    //          "Agregado: <cantidad> x <producto>"; si no, un mensaje de rechazo
	                    //          con el stock disponible.
	                    int codigo = leerCodigo(sc, catalogo.size());
	                    System.out.print("Cantidad: ");
	                    int cantidad = sc.nextInt();

	                    int idx = codigo - 1;
	                    ProductoOferta prod = catalogo.get(idx);

	                    if (prod.vender(cantidad)) {
	                        unidades[idx] += cantidad;
	                        System.out.println("Agregado: " + cantidad + " x " + prod.getNombre());
	                    } else {
	                        System.out.println("Venta rechazada. Stock disponible de "
	                                + prod.getNombre() + ": " + prod.getStock());
	                    }
	                    break;
	                }

	                case 3: {
	                    // TODO 7 · Opción 3: imprimirEncabezadoRecibo(); una línea por producto
	                    //          PEDIDO con imprimirLineaRecibo(...); calcule subtotal, IVA, total
	                    //          y ahorro por oferta, y termine con imprimirTotales(...).
	                    imprimirEncabezadoRecibo();
	                    double subtotal = 0.0;
	                    double ahorroTotal = 0.0;

	                    for (int i = 0; i < catalogo.size(); i++) {
	                        int cant = unidades[i];
	                        if (cant > 0) {
	                            ProductoOferta prod = catalogo.get(i);
	                            double precioUnit = prod.getPrecio();
	                            double importeSinOferta = cant * precioUnit;
	                            double importeConOferta = calcularImporteConOferta(prod, cant);
	                            double ahorroLinea = Math.max(0.0, importeSinOferta - importeConOferta);
	                            boolean conOferta = ahorroLinea > 0.0001;

	                            imprimirLineaRecibo(
	                                    prod.getNombre(),
	                                    cant,
	                                    precioUnit,
	                                    importeConOferta,
	                                    conOferta
	                            );

	                            subtotal += importeConOferta;
	                            ahorroTotal += ahorroLinea;
	                        }
	                    }

	                    double iva = subtotal * TARIFA_IVA;
	                    double total = subtotal + iva;
	                    imprimirTotales(subtotal, iva, total, ahorroTotal);
	                    break;
	                }

	                case 4: {
	                    // TODO 8 · Opción 4: código con leerCodigo(...), nuevo precio con el Scanner
	                    //          y cambio con setPrecio(). Muestre "Nuevo precio de <producto>:
	                    //          <precio>" o "Precio rechazado."
	                    int codigo = leerCodigo(sc, catalogo.size());
	                    System.out.print("Nuevo precio: ");
	                    double nuevoPrecio = sc.nextDouble();

	                    ProductoOferta prod = catalogo.get(codigo - 1);
	                    if (prod.setPrecio(nuevoPrecio)) {
	                        System.out.printf(Locale.US, "Nuevo precio de %s: %.2f%n",
	                                prod.getNombre(), prod.getPrecio());
	                    } else {
	                        System.out.println("Precio rechazado.");
	                    }
	                    break;
	                }

	                case 0:
	                    System.out.println("Gracias por su compra.");
	                    break;

	                default:
	                    System.out.println("Opción inválida.");
	                    break;
	            }
	        } while (opcion != 0);

	        sc.close();
	    }

	    private static double calcularImporteConOferta(ProductoOferta p, int cantidad) {
	        int uOferta = p.getUnidadesOferta();
	        int uPagadas = p.getUnidadesPagadas();
	        double precio = p.getPrecio();

	        if (u
	

}
 1
 package ec.edu.epn.poo.eb1b;

 import java.util.Locale;

 /**
 - Examen Bimestral I · Programación Avanzada (ITID433) · EPN
 - Clase Producto: la parte repetitiva ya está escrita.
 - Complete los tres métodos marcados con TODO 1 a 3 (no cambie lo demás).
  */
 public class Producto {
     public static final double IVA = 0.15;          // constante de la clase
     public static final int MAX_POR_VENTA = 20;     // tope de unidades por venta
     private static int creados = 0;                 // contador de la clase

     private final String nombre;
     private double precio;
     private int stock;

     public Producto(String nombre, double precio, int stock) {
         if (precio <= 0 || stock < 0) {
             throw new IllegalArgumentException(
                     "Datos inválidos: " + precio + ", " + stock);
         }
         this.nombre = nombre;
         this.precio = precio;
         this.stock = stock;
         creados++;
     }

     public String getNombre() {
         return nombre;
     }

     public double getPrecio() {
         return precio;
     }

     public static int getCreados() {
         return creados;
     }

     public double calcularSubtotal(int cantidad) {
         return precio * cantidad;
     }

     @Override
     public String toString() {
         return String.format(Locale.US, "%s ($%.2f, stock %d)",
                 nombre, precio, stock);
     }

     // ===================== COMPLETE DESDE AQUÍ =====================

     // TODO 1 · Getter del stock.
     public int getStock() {
         return stock;
     }

     // TODO 2 · Cambia el precio solo si el nuevo precio es mayor que 0
     //          y no supera el doble del precio actual.
     //          Devuelve true si lo cambió; false si lo rechazó (nada cambia).
     public boolean setPrecio(double nuevoPrecio) {
         if (nuevoPrecio > 0 && nuevoPrecio <= 2.0 * precio) {
             this.precio = nuevoPrecio;
             return true;
         }
         return false;
     }

     // TODO 3 · Vende solo si la cantidad está entre 1 y MAX_POR_VENTA
     //          y no supera el stock; en ese caso descuenta el stock.
     //          Devuelve true si vendió; false si rechazó (nada cambia).
     public boolean vender(int cantidad) {
         if (cantidad >= 1 && cantidad <= MAX_POR_VENTA && cantidad <= stock) {
             stock -= cantidad;
             return true;
         }
         return false;
     }
 }
 
 
 1 package ec.edu.epn.poo.eb1b;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * Examen Bimestral I · Programación Avanzada (ITID433) · EPN
 * Caja del bar. Ya están escritos el catálogo y los métodos
 * auxiliares de impresión y lectura. Complete main (TODO 4 a 8).
 * Esta clase compila cuando ProductoOferta tenga las firmas del diagrama.
 */
public class CajaBar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        // Catálogo (dado)
        ArrayList<ProductoOferta> catalogo = new ArrayList<>();
        catalogo.add(new ProductoOferta("Galletas", 0.60, 50));       // oferta por defecto (3x2)
        catalogo.add(new ProductoOferta("Jugo", 1.10, 30, 4, 3));
        catalogo.add(new ProductoOferta("Chocolate", 0.90, 10, 2, 1));
        catalogo.add(new ProductoOferta("Agua", 0.50, 60, 6, 5));

        // Unidades pedidas de cada producto, alineadas por índice con el catálogo
        int[] unidades = new int[catalogo.size()];
        int opcion;

        // TODO 4 · Menú: repita con do-while hasta que se elija 0. En cada vuelta
        //          llame a mostrarMenu(), lea la opción y atiéndala con un switch:
        //          1, 2, 3, 4, 0 (mensaje "Gracias por su compra.") y default
        //          (mensaje "Opción inválida.").
        //
        // TODO 5 · Opción 1: imprimirEncabezadoCatalogo() y una línea por producto
        //          con imprimirProductoCatalogo(...).
        //
        // TODO 6 · Opción 2: código con leerCodigo(...), cantidad con el Scanner y
        //          venta con vender(). Si se vendió, acumule en unidades y muestre
        //          "Agregado: <cantidad> x <producto>"; si no, un mensaje de rechazo
        //          con el stock disponible.
        //
        // TODO 7 · Opción 3: imprimirEncabezadoRecibo(); una línea por producto
        //          PEDIDO con imprimirLineaRecibo(...); calcule subtotal, IVA, total
        //          y ahorro por oferta, y termine con imprimirTotales(...).
        //
        // TODO 8 · Opción 4: código con leerCodigo(...), nuevo precio con el Scanner
        //          y cambio con setPrecio(). Muestre "Nuevo precio de <producto>:
        //          <precio>" o "Precio rechazado."

        sc.close();
    }

    // ================================================================
    //  MÉTODOS AUXILIARES (dados): úselos desde main; no los modifique
    // ================================================================

    // Muestra el menú y deja el cursor listo para leer la opción
    static void mostrarMenu() {
        System.out.println("=== BAR DEL CAMPUS ===");
        System.out.println("1. Ver catálogo");
        System.out.println("2. Agregar producto");
        System.out.println("3. Ver recibo");
        System.out.println("4. Actualizar precio");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    // Pide el código hasta que esté entre 1 y n, y lo devuelve
    static int leerCodigo(Scanner sc, int n) {
        int codigo;
        do {
            System.out.print("Código (1-" + n + "): ");
            codigo = sc.nextInt();
        } while (codigo < 1 || codigo > n);
        return codigo;
    }

    // Opción 1: encabezado del catálogo
    static void imprimirEncabezadoCatalogo() {
        System.out.printf("%-4s %-10s %6s %5s  %s%n",
                "Cód", "Producto", "Precio", "Stock", "Oferta");
    }

    // Opción 1: una línea del catálogo (código = posición + 1)
    static void imprimirProductoCatalogo(int codigo, ProductoOferta p) {
        System.out.printf(Locale.US,
                "%-4d %-10s %6.2f %5d  lleva %d, paga %d%n",
                codigo, p.getNombre(), p.getPrecio(), p.getStock(),
                p.getUnidadesOferta(), p.getUnidadesPagadas());
    }

    // Opción 3: título y encabezado del recibo
    static void imprimirEncabezadoRecibo() {
        System.out.println("============ RECIBO ============");
        System.out.printf("%-10s %4s %6s %8s%n",
                "Producto", "Cant", "P.Unit", "Importe");
    }

    // Opción 3: una línea del recibo; conOferta = true agrega la marca " *"
    static void imprimirLineaRecibo(String nombre, int cantidad,
                                    double precioUnitario, double importe,
                                    boolean conOferta) {
        System.out.printf(Locale.US, "%-10s %4d %6.2f %8.2f%s%n",
                nombre, cantidad, precioUnitario, importe,
                conOferta ? " *" : "");
    }

    // Opción 3: separador, totales y cierre del recibo
    static void imprimirTotales(double subtotal, double iva,
                                double total, double ahorro) {
        System.out.println("--------------------------------");
        System.out.printf(Locale.US, "%-22s %8.2f%n", "Subtotal", subtotal);
        System.out.printf(Locale.US, "%-22s %8.2f%n", "IVA 15%", iva);
        System.out.printf(Locale.US, "%-22s %8.2f%n", "TOTAL", total);
        System.out.printf(Locale.US, "%-22s %8.2f%n",
                "Ahorro por oferta (*)", ahorro);
        System.out.println("================================");
    }
}