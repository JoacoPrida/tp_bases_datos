package com.proyectoBD;

/**
 * Clase especial (POJO) para guardar el resultado de la consulta
 * del requisito 3. Contiene el reclamo completo y el conteo de sus llamados.
 */
public class ReclamoConteo {

    // --- Atributos ---
    
    // Contiene el objeto Reclamo completo
    private Reclamo reclamo; 
    
    // Contiene el número de llamados
    private int cantidad_llamados; 

    // --- Constructores ---
    public ReclamoConteo() {
        // Constructor vacío
    }

    public ReclamoConteo(Reclamo reclamo, int cantidad_llamados) {
        this.reclamo = reclamo;
        this.cantidad_llamados = cantidad_llamados;
    }

    // --- Getters y Setters ---

    public Reclamo getReclamo() {
        return reclamo;
    }

    public void setReclamo(Reclamo reclamo) {
        this.reclamo = reclamo;
    }

    public int getCantidad_llamados() {
        return cantidad_llamados;
    }

    public void setCantidad_llamados(int cantidad_llamados) {
        this.cantidad_llamados = cantidad_llamados;
    }

    /**
     * Un método simple para imprimir la información fácilmente
     */
    @Override
    public String toString() {
        return "Reclamo Nro: " + reclamo.getNro_reclamo() + 
               " | Fecha: " + reclamo.getFecha_hora() + 
               " | Cantidad de Rellamados: " + cantidad_llamados;
    }
}
