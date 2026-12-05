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
package org.elorrieta.gym.utils;

/**
 * Realiza los calculos de los ejercicios.
 */
public class CalculadoraEjercicio {
    private CalculadoraEjercicio() {
        /* This utility class should not be instantiated */
    }

    /**
     * Calcula el porcentaje completado.
     *
     * @param completados ejercicios terminados
     * @param total de ejercicios
     * @return porcentaje calculado
     */
    public static int calcularPorcentaje(int completados, int total) {
        int porcentaje = 0;
        if (total > 0) {
            porcentaje = completados * 100 / total;
        }

        return porcentaje;
    }

    /**
     * Convierte segundos a minutos y segundos.
     *
     * @param tiempo tiempo en segundos
     * @return tiempo en formato mm:ss
     */
    public static String formatearTiempo(int tiempo) {
        int minutos = tiempo / 60;
        int segundos = tiempo % 60;

        return String.format("%02d:%02d", minutos, segundos);
    }
}
