/**
 * Comida.java
 */
package edu.iudigital.ea4.modelo;

public class Comida extends Producto{

    private final boolean horneada;

    public Comida(String nombre, double precio, boolean horneada) {
        super(nombre, precio);
        this.horneada = horneada;
    }

    @Override
    public String categoria() {
        return horneada ? "Comida horneada" : "Comida preparada";
    }
}
