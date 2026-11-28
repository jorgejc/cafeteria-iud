package edu.iudigital.ea4.descuentos;

public record Regla(String nombre, ReglaDescuento calculo) {

    @Override
    public String toString() {
        return nombre;
    }
}
