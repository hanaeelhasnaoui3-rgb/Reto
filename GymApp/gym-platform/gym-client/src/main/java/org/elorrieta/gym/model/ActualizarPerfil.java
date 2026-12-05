/*
 * Copyright 2026 DAM Development Team
 *
 * Project: GymApp
 * Authors:
 * - Hajar Nassit
 * - Hanae El Hasnaoui
 * - Mohammed Aouragh 
 * - Brayan
 */
package org.elorrieta.gym.model;

/**
 * Guarda los datos que el usuario quiere actualizar en su perfil.
 */
public class ActualizarPerfil {

    private final String email;
    private final String nombre;
    private final String apellidos;
    private final String fechaNacimiento;
    private final String contrasena;

    /**
     * Crea un objeto con los datos del perfil que se van a actualizar.
     *
     * @param email email del usuario
     * @param nombre nombre del usuario
     * @param apellidos apellidos del usuario
     * @param fechaNacimiento fecha de nacimiento del usuario
     * @param contrasena hash de la nueva contrasena o null si no se cambia
     */
    public ActualizarPerfil(String email, String nombre, String apellidos, String fechaNacimiento, String contrasena) {

        this.email = email;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.contrasena = contrasena;
    }

    /**
     * Devuelve el email del usuario.
     *
     * @return email del usuario
     */
    public String getEmail() {
        return email;
    }

    /**
     * Devuelve el nombre del usuario.
     *
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve los apellidos del usuario.
     *
     * @return apellidos del usuario
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Devuelve la fecha de nacimiento del usuario.
     *
     * @return fecha de nacimiento del usuario
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Devuelve el hash de la nueva contrasena.
     *
     * @return hash de la contrasena o null si no se cambia
     */
    public String getContrasena() {
        return contrasena;
    }
}
