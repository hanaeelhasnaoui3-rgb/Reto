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
package org.elorrieta.gymserver.controlador;

import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.Respuesta;
import org.elorrieta.gymserver.modelo.dao.ProgresoDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ControladorProgreso {
    private static final Logger LOGGER = LoggerFactory.getLogger(ControladorProgreso.class);
    private final ProgresoDao progresoDao = new ProgresoDao();

    /** Devuelve la sesión actual guardada del usuario. */
    public Respuesta obtenerProgreso(String email) {
        Respuesta respuesta;
        try {
            SesionActual sesion = progresoDao.obtenerProgreso(email);
            respuesta = Respuesta.okProgreso(sesion);
        } catch (AccesoDatosException e) {
            LOGGER.error("Error al obtener el progreso del usuario", e);
            respuesta = Respuesta.error("Error al consultar el progreso");
        }

        return respuesta;
    }

    public Respuesta guardarProgreso(String email, SesionActual sesion) {
        Respuesta respuesta;
        try {
            progresoDao.guardarProgreso(email, sesion);
            respuesta = Respuesta.okProgreso(sesion);
        } catch (AccesoDatosException e) {
            LOGGER.error("Error al guardar el progreso del usuario", e);
            respuesta = Respuesta.error("Error al guardar el progreso");
        }

        return respuesta;
    }
}
