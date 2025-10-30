package com.proyectoBD;

import java.util.List; // <-- Importante añadir esto

public class Main {

    public static void main(String[] args) {
        
        System.out.println("--- INICIANDO PROGRAMA DE GESTIÓN ---");
        
        GestorConsultas gestor = new GestorConsultas();
        
        // --- REQUISITO 1: Insertar un usuario (Persona) ---
        System.out.println("\n[Prueba 1: Insertar Usuario (Persona)]");
        boolean exitoInsercion = gestor.insertarUsuarioPersona("777-8888", "Plaza Central 456", 99888777);
        if (exitoInsercion) {
            System.out.println("Prueba 1 finalizada con éxito.");
        } else {
            System.err.println("Prueba 1 falló.");
        }

        System.out.println("-----------------------------------------");

        // --- REQUISITO 2: Eliminar un reclamo ---
        // (Vamos a eliminar el reclamo N° 3, que creamos en los datos de prueba)
        System.out.println("\n[Prueba 2: Eliminar Reclamo N° 3]");
        boolean exitoEliminacion = gestor.eliminarReclamo(3);
        if (exitoEliminacion) {
            System.out.println("Prueba 2 finalizada con éxito.");
            System.out.println("(Revisa tu tabla 'reclamos_baja' en MySQL, ¡debería tener el registro!)");
        } else {
            System.err.println("Prueba 2 falló.");
        }

        System.out.println("-----------------------------------------");

        // --- REQUISITO 3: Listar reclamos de un usuario (con conteo) ---
        // (Vamos a listar los reclamos del usuario N° 1)
        System.out.println("\n[Prueba 3: Listar Reclamos de Usuario N° 1]");
        
        // ID del usuario que creamos en los datos de prueba
        int idUsuarioConsultar = 1; 
        
        List<ReclamoConteo> misReclamos = gestor.listarReclamosDeUsuario(idUsuarioConsultar);
        
        if (misReclamos.isEmpty()) {
            System.out.println("El usuario " + idUsuarioConsultar + " no tiene reclamos.");
        } else {
            System.out.println("Se encontraron " + misReclamos.size() + " reclamos para el usuario " + idUsuarioConsultar + ":");
            
            for (ReclamoConteo rc : misReclamos) {
                // Usamos el método .toString() que definimos en ReclamoConteo.java
                System.out.println("  -> " + rc.toString());
            }
        }
        System.out.println("\n--- FIN DEL PROGRAMA ---");
    }
}