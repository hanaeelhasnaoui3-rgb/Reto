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

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymcommon.modelo.Serie;

/**
 * Realiza los cálculos necesarios para el historial.
 *
 * No accede a Firebase ni modifica la interfaz.
 */
public class CalculadoraHistorial {
    /**
     * Calcula el tiempo previsto de un ejercicio. Incluye la duración y el descanso
     * de cada serie.
     *
     * @param series series del ejercicio
     * @return tiempo previsto en segundos
     */
    public static int calcularTiempoEjercicio(List<Serie> series) {

        int tiempo = 0;

        if (series != null) {
            for (Serie serie : series) {
                if (serie != null) {
                    System.out.println("Serie: " + serie.getNombre());
                    System.out.println("Duracion: " + serie.getDuracionSegundos());
                    System.out.println("Descanso: " + serie.getDescansoSegundos());

                    tiempo += serie.getDuracionSegundos();
                    tiempo += serie.getDescansoSegundos();
                }
            }
        }

        return tiempo;
    }

    /**
     * Calcula el tiempo previsto de un workout. Requiere que sus ejercicios tengan
     * las series cargadas.
     *
     * @param ejercicios ejercicios del workout
     * @return tiempo previsto en segundos
     */
    public static int calcularTiempoWorkout(List<Ejercicio> ejercicios) {

        int tiempo = 0;

        if (ejercicios != null) {
            for (Ejercicio ejercicio : ejercicios) {
                if (ejercicio != null) {
                    tiempo += calcularTiempoEjercicio(ejercicio.getSeries());
                }
            }
        }

        return tiempo;
    }

    /**
     * Convierte segundos al formato minutos:segundos.
     *
     * @param segundosTotales tiempo en segundos
     * @return tiempo formateado
     */
    public static String formatearTiempo(int segundosTotales) {

        int minutos = segundosTotales / 60;
        int segundos = segundosTotales % 60;

        return String.format("%02d:%02d", minutos, segundos);
    }

    /**
     * format date
     * @param fechaIso fecha input
     * @return return formated date
     */
    public static String formatearFecha(String fechaIso) {
        String resultado = "";
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        if (!StringUtils.isBlank(fechaIso)) {
            try {
                LocalDateTime fecha = LocalDateTime.parse(fechaIso);
                resultado = fecha.format(formatoFecha);
            } catch (DateTimeParseException e) {
                resultado = fechaIso;
            }
        }

        return resultado;
    }
}
