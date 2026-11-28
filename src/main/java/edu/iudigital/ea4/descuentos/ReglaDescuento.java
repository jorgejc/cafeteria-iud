package edu.iudigital.ea4.descuentos;

@FunctionalInterface
public interface ReglaDescuento {
    double calcularDescuento(double subtotal);
}
