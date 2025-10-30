
package com.proyectoBD;
//package com; // <-- AÑADE ESTA LÍNEA AL INICIO DE TODO
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // --- CONFIGURACIÓN DE LA CONEXIÓN ---
    // TODO: Ajusta estos valores a tu configuración local
    
    // El nombre de tu base de datos es "Esquema_Proyecto"
    // LÍNEA INCORRECTA (la que tienes):
// private static final String URL_BD = "jdbc:mysql://localhost:3306/proyecto_bd_final";

// LÍNEA CORRECTA (la que debes poner):
    private static final String URL_BD = "jdbc:mysql://localhost:3306/Esquema_Proyecto";
    
    // El usuario de tu MySQL (comúnmente "root")
    private static final String USUARIO_BD = "root"; 
    
    // La contraseña de tu usuario MySQL
    private static final String CONTRASENA_BD = "2517";
    // ------------------------------------


    /**
     * Método estático para obtener una conexión a la base de datos.
     */
    public static Connection getConnection() {
        Connection conexion = null;
        try {
            // 1. Cargar el driver (aunque en JDBC 4.0+ es a menudo automático)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Establecer la conexión
            conexion = DriverManager.getConnection(URL_BD, USUARIO_BD, CONTRASENA_BD);
            
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos.");
            e.printStackTrace();
        }
        
        return conexion;
    }

    /**
     * Método de prueba simple para verificar la conexión.
     */
    public static void main(String[] args) {
        System.out.println("Intentando conectar a la base de datos...");
        
        // Usamos try-with-resources para que la conexión se cierre sola
        try (Connection testConexion = getConnection()) {
            
            if (testConexion != null && !testConexion.isClosed()) {
                System.out.println("¡CONEXIÓN EXITOSA!");
                System.out.println("Conectado a: " + testConexion.getCatalog());
            } else {
                System.err.println("FALLO EN LA CONEXIÓN.");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}