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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.EjercicioDao;
import org.junit.jupiter.api.Test;

/** Pruebas de EjercicioDao: ejercicios de un workout. */
class EjercicioDaoTest {

    private final EjercicioDao ejercicioDao = new EjercicioDao();

    @Test
    void listarEjerciciosDeUnWorkoutQueExiste() throws AccesoDatosException {
        List<Ejercicio> ejercicios = ejercicioDao.listarEjercicios(String.valueOf(DatosPrueba.WORKOUT_ID));

        assertFalse(ejercicios.isEmpty(), "El workout " + DatosPrueba.WORKOUT_ID + " no tiene ejercicios");
    }

    @Test
    void listarEjerciciosDeUnWorkoutQueNoExisteDevuelveListaVacia() throws AccesoDatosException {
        List<Ejercicio> ejercicios = ejercicioDao.listarEjercicios("no-existe");

        assertTrue(ejercicios.isEmpty());
    }
}
