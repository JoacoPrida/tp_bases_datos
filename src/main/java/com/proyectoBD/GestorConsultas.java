package com.proyectoBD;

// --- 1. IMPORTS NECESARIOS ---
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorConsultas {

    // --- 2. MÉTODO DE INSERTAR (El que ya tenías) ---
    /**
     * Inserta un nuevo usuario (Persona) usando una transacción.
     * Inserta en 'usuario' y luego en 'persona'.
     */
    public boolean insertarUsuarioPersona(String telefono, String direccion, int dni) {
        
        String sqlUsuario = "INSERT INTO usuario (telefono, direccion) VALUES (?, ?)";
        String sqlPersona = "INSERT INTO persona (id_usuario, dni) VALUES (?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmtUsuario = null;
        PreparedStatement pstmtPersona = null;
        ResultSet generatedKeys = null;
        
        try {
            // Obtenemos la conexión de tu clase
            conn = ConexionBD.getConnection(); 
            if (conn == null) {
                System.err.println("Error: No se pudo obtener la conexión.");
                return false;
            }

            // --- INICIO DE LA TRANSACCIÓN ---
            conn.setAutoCommit(false); 
            
            // --- 1. Insertar en 'usuario' ---
            pstmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS);
            pstmtUsuario.setString(1, telefono);
            pstmtUsuario.setString(2, direccion);
            
            int filasAfectadas = pstmtUsuario.executeUpdate();
            
            if (filasAfectadas == 0) {
                throw new SQLException("Falló la creación del usuario, no se insertaron filas.");
            }
            
            // --- 2. Obtener el ID generado ---
            long idUsuarioGenerado = -1;
            generatedKeys = pstmtUsuario.getGeneratedKeys();
            if (generatedKeys.next()) {
                idUsuarioGenerado = generatedKeys.getLong(1);
            } else {
                throw new SQLException("Falló la creación del usuario, no se obtuvo el ID.");
            }
            
            // --- 3. Insertar en 'persona' ---
            pstmtPersona = conn.prepareStatement(sqlPersona);
            pstmtPersona.setLong(1, idUsuarioGenerado);
            pstmtPersona.setInt(2, dni);
            pstmtPersona.executeUpdate();
            
            // --- FIN (COMMIT) ---
            conn.commit(); 
            
            System.out.println("¡Usuario (Persona) insertado con éxito! ID = " + idUsuarioGenerado);
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error en la transacción. Haciendo rollback...");
            try {
                if (conn != null) {
                    conn.rollback(); // Deshacemos todo si algo falla
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
            
        } finally {
            // --- 4. Cerrar todos los recursos ---
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (pstmtUsuario != null) pstmtUsuario.close();
                if (pstmtPersona != null) pstmtPersona.close();
                if (conn != null) {
                    conn.setAutoCommit(true); // Restaurar modo auto-commit
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    // --- 3. MÉTODO DE ELIMINAR (El nuevo) ---
    /**
     * Elimina un reclamo de la base de datos usando su número de reclamo.
     */
    public boolean eliminarReclamo(int nroReclamo) {
        
        String sql = "DELETE FROM reclamo WHERE nro_reclamo = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = ConexionBD.getConnection();
            if (conn == null) {
                System.err.println("Error: No se pudo obtener la conexión.");
                return false;
            }

            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, nroReclamo); // Asignamos el ID al ?

            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Reclamo Nro " + nroReclamo + " eliminado con éxito.");
                return true;
            } else {
                System.out.println("No se encontró ningún reclamo con el Nro " + nroReclamo + ".");
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar el reclamo.");
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    // --- 4. MÉTODO DE LISTAR (El nuevo) ---
    /**
     * Requisito 3: Lista todos los reclamos de un usuario específico,
     * incluyendo la cantidad de rellamados que tuvo cada reclamo.
     */
    public List<ReclamoConteo> listarReclamosDeUsuario(int idUsuario) {
        
        List<ReclamoConteo> resultados = new ArrayList<>();
        
        String sql = "SELECT r.nro_reclamo, r.fecha_hora, r.id_usuario, r.cod_motivo, r.fecha_solucion, " +
                     "       COUNT(l.nro_llamado) AS cantidad_llamados " +
                     "FROM reclamo r " +
                     "LEFT JOIN llamado l ON r.nro_reclamo = l.nro_reclamo " +
                     "WHERE r.id_usuario = ? " +
                     "GROUP BY r.nro_reclamo, r.fecha_hora, r.id_usuario, r.cod_motivo, r.fecha_solucion";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = ConexionBD.getConnection();
            if (conn == null) {
                System.err.println("Error: No se pudo obtener la conexión.");
                return resultados; // Devuelve lista vacía
            }

            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idUsuario); 

            rs = pstmt.executeQuery();

            while (rs.next()) {
                Reclamo reclamo = new Reclamo();
                reclamo.setNro_reclamo(rs.getInt("nro_reclamo"));
                reclamo.setFecha_hora(rs.getTimestamp("fecha_hora").toLocalDateTime());
                reclamo.setId_usuario(rs.getInt("id_usuario"));
                reclamo.setCod_motivo(rs.getInt("cod_motivo"));
                
                if (rs.getTimestamp("fecha_solucion") != null) {
                    reclamo.setFecha_solucion(rs.getTimestamp("fecha_solucion").toLocalDateTime());
                }

                int conteo = rs.getInt("cantidad_llamados");
                
                ReclamoConteo itemResultado = new ReclamoConteo(reclamo, conteo);
                resultados.add(itemResultado);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar los reclamos.");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return resultados; 
    }


} // <-- ESTA ES LA LLAVE DE CIERRE FINAL DE LA CLASE