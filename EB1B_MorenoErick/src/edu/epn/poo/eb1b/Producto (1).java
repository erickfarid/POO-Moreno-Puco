package ec.edu.epn.poo.eb1;

import java.util.Locale;

/**
 * Examen Bimestral I · Programación Avanzada (ITID433) · EPN
 * Clase Producto: la parte repetitiva ya está escrita.
 * Complete los tres métodos marcados con TODO 1 a 3 (no cambie lo demás).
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
