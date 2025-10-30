package com.proyectoBD;

// Esta clase NO extiende "Model". Es un simple contenedor de datos (POJO).
// Su única función es ser un "formulario" para guardar los datos de un usuario.
public class Usuario {

    // 1. Atributos (privados)
    private int id_usuario;
    private String telefono;
    private String direccion;

    // 2. Constructores
    // Un constructor vacío (útil para crear el objeto y llenarlo después)
    public Usuario() {
    }
    
    // Un constructor completo (útil para crear el objeto ya lleno)
    public Usuario(int id_usuario, String telefono, String direccion) {
        this.id_usuario = id_usuario;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // 3. Getters y Setters
    // (Son los métodos que permiten al "mensajero" (GestorConsultas)
    // leer y escribir los atributos privados)

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}