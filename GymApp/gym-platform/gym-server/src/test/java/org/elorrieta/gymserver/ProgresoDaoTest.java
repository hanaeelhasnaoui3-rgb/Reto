/*
 * Copyright 2026 DAM Development Team
 *
 * Project: GymApp
 * Authors:
 * - H
 * - H
 * - M
 * - B
 */
package org.elorrieta.gymserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.ProgresoDao;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Pruebas de ProgresoDao: guardar y leer el progreso. */
class ProgresoDaoTest {

    private final ProgresoDao progresoDao = new ProgresoDao();

    /**
     * Antes de todas las pruebas, crea el usuario de prueba si no existe.
     *
     * @throws AccesoDatosException si falla Firestore
     */
    @BeforeAll
    static void prepararDatos() throws AccesoDatosException {
        DatosPrueba.crearUsuarioPrueba();
    }

    @Test
    void guardarProgresoYLeerlo() throws AccesoDatosException {
        SesionActual sesion = new SesionActual();
        sesion.setWorkoutId(DatosPrueba.WORKOUT_ID);
        sesion.setEjercicioActual(DatosPrueba.EJERCICIO_ID);
        sesion.setSerieActual(2);
        sesion.setEstado("EN_CURSO");

        progresoDao.guardarProgreso(DatosPrueba.EMAIL, sesion);
        SesionActual leida = progresoDao.obtenerProgreso(DatosPrueba.EMAIL);

        assertNotNull(leida);
        assertEquals(2, leida.getSerieActual());
        assertEquals("EN_CURSO", leida.getEstado());
    }

    @Test
    void obtenerProgresoDeUsuarioQueNoExisteDevuelveNull() throws AccesoDatosException {
        SesionActual sesion = progresoDao.obtenerProgreso(DatosPrueba.EMAIL_NO_EXISTE);

        assertNull(sesion);
    }
}
