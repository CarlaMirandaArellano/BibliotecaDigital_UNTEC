package cl.untec.biblioteca.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para obtener conexiones a la base de datos MySQL.
 * Usa el patrón Singleton para la configuración.
 */
public class ConexionDB {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/biblioteca_untec"
            + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";

    // Constructor privado: nadie puede instanciar esta clase
    private ConexionDB() {
    }

    /**
     * Abre y devuelve una conexión a la base de datos.
     * Cada operación debe abrir su conexión y cerrarla al terminar.
     */
    public static Connection obtener() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado", e);
        }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
 