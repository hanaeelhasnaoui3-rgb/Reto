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
package org.elorrieta.gymserver.util.enums;

/** Texts the server sends back to the client. Messages with {@code %s} use {@link #getMsg(Object)}. */
public enum Mensajes {

    // REQUESTS
    MENSAJE_VACIO("Mensaje vacío."),
    MENSAJE_NO_VALIDO("Mensaje no válido."),
    PETICION_NO_VALIDA("Petición no válida."),
    ACCION_DESCONOCIDA("Acción desconocida: %s."),

    // LOGIN
    CREDENCIALES_INVALIDAS("Usuario o contraseña incorrectos."),

    // REGISTRO
    CAMPOS_VACIOS("Rellena todos los campos obligatorios."),
    USUARIO_YA_EXISTE("El correo electrónico ya está registrado."),
    USUARIO_NO_ENCONTRADO("Usuario no encontrado"),

    // GENERAL
    ERROR_SERVIDOR("Error del servidor. Inténtalo de nuevo más tarde."),
    HISTORIAL_VACIO("No hay datos en el historial");

    private final String texto;

    Mensajes(String texto) {
        this.texto = texto;
    }

    /** Returns the message as is. */
    public String getMsg() {
        return texto;
    }

    /** Returns the message, replacing its {@code %s} with the given value. */
    public String getMsg(Object valor) {
        return String.format(texto, valor);
    }
}
