


desde aqui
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

        		
        		y el otro desde aqui
        		
        		
        		