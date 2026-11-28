/**
 * ConexionBD.java
 */
package edu.iudigital.ea4.datos;

import java.sql.*;

public class ConexionBD {

    private static final String DRIVER = "org.sqlite.JDBC";
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    private static final String CREAR_TABLA = """
            CREATE TABLE IF NOT EXISTS pedidos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha TEXT NOT NULL,
                regla TEXT NOT NULL,
                subtotal REAL NOT NULL,
                descuento REAL NOT NULL,
                total REAL NOT NULL
            )
            """;

    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public EstadoConexion probar() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            return new EstadoConexion(false,
                    "No se encontro el driver " + DRIVER + " en el classpath."
                            + System.lineSeparator()
                            + "Agregue el conector de SQLite en File, Project Structure, Libraries.");
        }

        try (Connection conexion = abrir();
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(CREAR_TABLA);
            DatabaseMetaData datos = conexion.getMetaData();

            return new EstadoConexion(true,
                    "Conexion establecida con " + datos.getDatabaseProductName()
                            + " " + datos.getDatabaseProductVersion()
                            + System.lineSeparator()
                            + "Base de datos " + URL
                            + System.lineSeparator()
                            + "La tabla pedidos esta disponible.");

        } catch (SQLException e) {
            return new EstadoConexion(false,
                    "No fue posible conectar con la base de datos."
                            + System.lineSeparator()
                            + "Mensaje: " + e.getMessage()
                            + System.lineSeparator()
                            + "Estado SQL: " + e.getSQLState());
        }
    }
}
