package edu.iudigital.ea4.datos;

public record PedidoGuardado(int id, String fecha, String regla,
                             double subtotal, double descuento, double total) {
}
