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
