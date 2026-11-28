/**
 * Pedido.java
 */
package edu.iudigital.ea4.modelo;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto producto) {
        productos.add(producto);
    }

    public void vaciar() {
        productos.clear();
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }

    public int cantidad() {
        return productos.size();
    }

    public List<Producto> getProductos() {
        return List.copyOf(productos);
    }

    public double subtotal() {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

}
