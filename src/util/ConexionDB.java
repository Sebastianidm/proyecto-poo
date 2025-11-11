package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    // Configura los datos de tu conexión
    private static final String URL = "jdbc:mysql://localhost:3306/minimarket_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "admin123"; // 

    /**
     * Método para obtener una conexión a la base de datos.
     */
    public static Connection getConnection() {
        Connection conexion = null;
        try {
            // 1. Registrar el driver (Aunque es automático en JDBC 4+, es buena práctica)
            // Class.forName("com.mysql.cj.jdbc.Driver"); // Descomentar si usas un .jar antiguo

            // 2. Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            
            // System.out.println("¡Conexión exitosa a la BD!"); // Descomentar para probar

        } catch (SQLException e) {
            System.err.println("Error al conectar a la BD: " + e.getMessage());
            e.printStackTrace();
        }
        
        return conexion;
    }

    public static void main(String[] args) {
        // --- PEQUEÑA PRUEBA RÁPIDA ---
        // Haz clic derecho en este archivo > Run File
        // Si la consola dice "¡Conexión exitosa!", estás listo.
        if (getConnection() != null) {
            System.out.println("¡Conexión exitosa!");
        } else {
            System.err.println("Falló la conexión.");
        }
    }
}