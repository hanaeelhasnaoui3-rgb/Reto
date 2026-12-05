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

/** Actions a client can ask the server to perform. */
public enum Operacion {
    LOGIN,
    REGISTRO,
    ACTUALIZAR_PERFIL,
    OBTENER_WORKOUTS,
    OBTENER_SERIES,
    OBTENER_HISTORIAL,
    OBTENER_PROGRESO,
    OBTENER_CATALOGO,
    GUARDAR_HISTORIAL,
    GUARDAR_PROGRESO;

    /**
     * Finds an operation by its name, ignoring case.
     *
     * @param text the operation name
     * @return the matching operation, or null if not found
     */
    public static Operacion fromString(String text) {
        Operacion op = null;

        if (text != null) {
            for (Operacion operacion : values()) {
                if (operacion.name().equalsIgnoreCase(text)) {
                    op = operacion;
                    break;
                }
            }
        }

        return op;
    }
}
