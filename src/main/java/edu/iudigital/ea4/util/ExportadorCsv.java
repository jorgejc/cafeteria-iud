/**
 * ExportadorCsv.java
 */
package edu.iudigital.ea4.util;

import edu.iudigital.ea4.datos.PedidoGuardado;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class ExportadorCsv {

    public int exportar(List<PedidoGuardado> pedidos, Path destino) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            escritor.write("id,fecha,regla,subtotal,descuento,total");
            escritor.newLine();

            for (PedidoGuardado pedido : pedidos) {
                escritor.write(pedido.id()
                        + "," + pedido.fecha()
                        + ",\"" + pedido.regla() + "\""
                        + "," + String.format(Locale.US, "%.2f", pedido.subtotal())
                        + "," + String.format(Locale.US, "%.2f", pedido.descuento())
                        + "," + String.format(Locale.US, "%.2f", pedido.total()));
                escritor.newLine();
            }
        }
        return pedidos.size();
    }
}
