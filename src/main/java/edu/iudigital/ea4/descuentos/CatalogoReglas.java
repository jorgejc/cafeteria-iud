/**
 * CatalogoReglas.java
 */
package edu.iudigital.ea4.descuentos;

import java.util.List;

public class CatalogoReglas {

    public static List<Regla> reglas() {
        return List.of(
                new Regla("Sin descuento",
                        subtotal -> 0),

                new Regla("Mayor a 10.000 aplica 15 por ciento",
                        subtotal -> subtotal > 10000 ? subtotal * 0.15 : 0),

                new Regla("Mayor a 30.000 aplica 20 por ciento",
                        subtotal -> subtotal > 30000 ? subtotal * 0.20 : 0),

                new Regla("Combo del dia, 2.000 fijos desde 15.000",
                        subtotal -> subtotal >= 15000 ? 2000 : 0));
    }

}
