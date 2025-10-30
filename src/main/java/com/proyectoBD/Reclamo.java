package com.proyectoBD;

// Necesitamos importar esta clase para manejar las fechas
import java.time.LocalDateTime;

/**
 * Clase Modelo (POJO) que representa la tabla 'reclamo'.
 * Solo se usa para contener datos.
 */
public class Reclamo {

    // --- Atributos ---
    private int nro_reclamo;
    private LocalDateTime fecha_hora;
    private int id_usuario;
    private int cod_motivo;
    private LocalDateTime fecha_solucion; // Puede ser null

    // --- Constructores ---
    public Reclamo() {
        // Constructor vacío
    }

    public Reclamo(int nro_reclamo, LocalDateTime fecha_hora, int id_usuario, int cod_motivo, LocalDateTime fecha_solucion) {
        this.nro_reclamo = nro_reclamo;
        this.fecha_hora = fecha_hora;
        this.id_usuario = id_usuario;
        this.cod_motivo = cod_motivo;
        this.fecha_solucion = fecha_solucion;
    }

    // --- Getters y Setters ---

    public int getNro_reclamo() {
        return nro_reclamo;
    }

    public void setNro_reclamo(int nro_reclamo) {
        this.nro_reclamo = nro_reclamo;
    }

    public LocalDateTime getFecha_hora() {
        return fecha_hora;
    }

    public void setFecha_hora(LocalDateTime fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getCod_motivo() {
        return cod_motivo;
    }

    public void setCod_motivo(int cod_motivo) {
        this.cod_motivo = cod_motivo;
    }

    public LocalDateTime getFecha_solucion() {
        return fecha_solucion;
    }

    public void setFecha_solucion(LocalDateTime fecha_solucion) {
        this.fecha_solucion = fecha_solucion;
    }
}