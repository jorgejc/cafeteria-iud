/**
 * Carta.java
 */
package edu.iudigital.ea4.modelo;

import java.util.List;

public class Carta {

    public static List<Producto> productos() {
        return List.of(
                new Bebida("Tinto campesino", 2500, true),
                new Bebida("Capuchino", 7500, true),
                new Bebida("Jugo de mango", 6000, false),
                new Bebida("Limonada de coco", 9000, false),
                new Comida("Croissant de queso", 5500, true),
                new Comida("Brownie", 4800, true),
                new Comida("Sandwich de pollo", 12000, false),
                new Comida("Arepa de huevo", 4000, false));
    }
}
