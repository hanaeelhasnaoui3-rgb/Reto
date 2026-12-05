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
package org.elorrieta.gymserver.modelo;

import java.util.List;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workouts;

/** What the server sends back to the client. */
public class Respuesta {

    private boolean ok;
    private String error;
    private Usuario usuario;
    private List<Serie> series;
    private Workouts workouts;
    private Ejercicio ejercicio;
    private List<HistorialDTO> historial;
    private SesionActual progreso;
    private Integer nivel;

    public Respuesta() {}

    public static Respuesta ok() {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        return respuesta;
    }

    public static Respuesta okUsuario(Usuario usuario) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        respuesta.usuario = usuario;
        return respuesta;
    }

    public static Respuesta okProgreso(SesionActual progreso) {

        Respuesta respuesta = new Respuesta();

        respuesta.ok = true;
        respuesta.progreso = progreso;

        return respuesta;
    }

    public static Respuesta okHistorial(List<HistorialDTO> historial) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        respuesta.historial = historial;
        return respuesta;
    }

    public static Respuesta okWorkouts(Workouts workouts) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        respuesta.workouts = workouts;
        return respuesta;
    }

    public static Respuesta okNivel(int nivel) {

        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        respuesta.nivel = nivel;

        return respuesta;
    }

    public static Respuesta error(String mensaje) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = false;
        respuesta.error = mensaje;
        return respuesta;
    }

    public static Respuesta okSeries(List<Serie> series) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = true;
        respuesta.series = series;
        return respuesta;
    }

    public static Respuesta okEjercicio(Ejercicio ejer) {

        Respuesta respuesta = new Respuesta();

        respuesta.ok = true;
        respuesta.ejercicio = ejer;

        return respuesta;
    }

    public Workouts getWorkouts() {
        return workouts;
    }

    public List<Serie> getSeries() {
        return series;
    }

    public boolean isOk() {
        return ok;
    }

    public String getError() {
        return error;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public SesionActual getProgreso() {
        return progreso;
    }
}
