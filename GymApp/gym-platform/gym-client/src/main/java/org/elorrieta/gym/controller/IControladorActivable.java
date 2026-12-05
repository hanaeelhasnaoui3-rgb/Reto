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
package org.elorrieta.gym.controller;

/**
 * Interfaz para controlar cuando se muestra o se oculta una pantalla.
 */
public interface IControladorActivable {

    /**
     * Se ejecuta cuando se va a mostrar la pantalla.
     * Permite cargar o actualizar los datos.
     */
    void onMostrar();

    /**
     * Se ejecuta cuando se sale de la pantalla.
     * Es opcional porque tiene una implementacion por defecto.
     */
    default void onOcultar() {}
}
