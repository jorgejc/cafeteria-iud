package edu.iudigital.ea4.descuentos;

public record ResultadoDescuento(String regla, double subtotal, double descuento, double total) {

    public static ResultadoDescuento calcular(double subtotal, Regla regla) {
        double descuento = regla.calculo().calcularDescuento(subtotal);
        return new ResultadoDescuento(regla.nombre(), subtotal, descuento, subtotal - descuento);
    }

    public double porcentajeAplicado() {
        return subtotal == 0 ? 0 : descuento * 100 / subtotal;
    }

}
