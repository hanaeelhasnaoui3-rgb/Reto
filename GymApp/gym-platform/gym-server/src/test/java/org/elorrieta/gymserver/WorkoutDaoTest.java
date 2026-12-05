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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymcommon.modelo.Workout;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.WorkoutDao;
import org.junit.jupiter.api.Test;

/** Pruebas de WorkoutDao: workouts por nivel y catalogo completo. */
class WorkoutDaoTest {

    private final WorkoutDao workoutDao = new WorkoutDao();

    @Test
    void listarWorkoutsSoloDevuelveHastaElNivelPedido() throws AccesoDatosException {
        Workouts workouts = workoutDao.listarWorkouts(1);

        for (Workout workout : workouts.getWorkouts()) {
            assertTrue(workout.getNivel() <= 1, workout.getNombre() + " es de nivel " + workout.getNivel());
        }
    }

    @Test
    void listarWorkoutsConNivelNegativoDevuelveListaVacia() throws AccesoDatosException {
        Workouts workouts = workoutDao.listarWorkouts(-1);

        assertTrue(workouts.getWorkouts().isEmpty());
    }

    @Test
    void catalogoCompletoTraeEjerciciosYSeries() throws AccesoDatosException {
        Workouts catalogo = workoutDao.listarCatalogoCompleto();

        assertFalse(catalogo.getWorkouts().isEmpty(), "No hay workouts en Firestore");

        for (Workout workout : catalogo.getWorkouts()) {
            assertNotNull(workout.getEjercicios());

            for (Ejercicio ejercicio : workout.getEjercicios()) {
                assertNotNull(ejercicio.getSeries());
            }
        }
    }
}
