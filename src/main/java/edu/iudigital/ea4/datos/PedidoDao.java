/**
 * PedidoDao.java
 */
package edu.iudigital.ea4.datos;

import edu.iudigital.ea4.descuentos.ResultadoDescuento;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PedidoDao {

    private static final String INSERTAR =
            "INSERT INTO pedidos (fecha, regla, subtotal, descuento, total) VALUES (?, ?, ?, ?, ?)";

    private static final String LISTAR =
            "SELECT id, fecha, regla, subtotal, descuento, total FROM pedidos ORDER BY id DESC";

    private final ConexionBD conexionBD;

    public PedidoDao(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    public int guardar(ResultadoDescuento resultado) throws SQLException {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        try (Connection conexion = conexionBD.abrir();
             PreparedStatement sentencia = conexion.prepareStatement(INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, fecha);
            sentencia.setString(2, resultado.regla());
            sentencia.setDouble(3, resultado.subtotal());
            sentencia.setDouble(4, resultado.descuento());
            sentencia.setDouble(5, resultado.total());
            sentencia.executeUpdate();

            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                return llaves.next() ? llaves.getInt(1) : 0;
            }
        }
    }

    public List<PedidoGuardado> listar() throws SQLException {
        List<PedidoGuardado> pedidos = new ArrayList<>();

        try (Connection conexion = conexionBD.abrir();
             PreparedStatement sentencia = conexion.prepareStatement(LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                pedidos.add(new PedidoGuardado(
                        resultado.getInt("id"),
                        resultado.getString("fecha"),
                        resultado.getString("regla"),
                        resultado.getDouble("subtotal"),
                        resultado.getDouble("descuento"),
                        resultado.getDouble("total")));
            }
        }
        return pedidos;
    }
}
