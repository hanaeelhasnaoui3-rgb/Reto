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
package org.elorrieta.gym.utils.enums;

/**
 * Actions the client can ask the server to do They must match the server enum
 * operacion list.
 */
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
}
