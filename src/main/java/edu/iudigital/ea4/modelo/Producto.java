/**
 * Producto.java
 */
package edu.iudigital.ea4.modelo;

public abstract class Producto {
    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public abstract String categoria();
    public String descripcion() {
        return categoria() + " " + nombre;
    }

    @Override
    public String toString() {
        return nombre + "   $" + String.format("%,.0f", precio);
    }

}
