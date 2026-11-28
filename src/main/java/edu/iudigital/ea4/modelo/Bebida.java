/**
 * Bebida.java
 */
package edu.iudigital.ea4.modelo;

public class Bebida extends Producto{

    private final boolean caliente;

    public Bebida(String nombre, double precio, boolean caliente) {
        super(nombre, precio);
        this.caliente = caliente;
    }

    @Override
    public String categoria() {
        return caliente ? "Bebida caliente" : "Bebida fria";
    }
}