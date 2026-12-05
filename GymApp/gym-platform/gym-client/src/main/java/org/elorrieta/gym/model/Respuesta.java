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

import java.util.ArrayList;
import java.util.List;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workouts;

/** What the server answers. If ok is false, the error says why. */
public class Respuesta {

    private boolean ok;
    private String error;
    private Usuario usuario;
    private ArrayList<Serie> series;
    private Workouts workouts;
    private List<HistorialDTO> historial;
    private SesionActual progreso;
    private Integer nivel;

    public Respuesta() {}

    public static Respuesta error(String mensaje) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = false;
        respuesta.error = mensaje;
        return respuesta;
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

    public ArrayList<Serie> getSeries() {
        return series;
    }

    public Workouts getWorkouts() {
        return workouts;
    }

    public List<HistorialDTO> getHistorial() {
        return historial;
    }

    public SesionActual getProgreso() {
        return progreso;
    }

    public Integer getNivel() {
        return nivel;
    }
}
