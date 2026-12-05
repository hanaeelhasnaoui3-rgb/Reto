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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.HistorialDAO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Pruebas de HistorialDAO: guardar y leer el historial.
 *
 * <p>Cada vez que se ejecutan, el usuario de prueba guarda una linea mas de historial.
 */
class HistorialDAOTest {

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
    void guardarHistorialYLeerloElPrimero() throws AccesoDatosException {
        String fecha = LocalDateTime.now().toString();

        HistorialDTO historial = new HistorialDTO();
        historial.setWorkoutId(DatosPrueba.WORKOUT_ID);
        historial.setNombreWorkout("Workout JUnit");
        historial.setFecha(fecha);
        historial.setEstado("WORKOUT_COMPLETADO");
        historial.setEjerciciosCompletados(2);
        historial.setTotalEjercicios(2);
        historial.setTiempoReal(60);

        HistorialDAO.guardarHistorial(DatosPrueba.EMAIL, historial);
        List<HistorialDTO> lista = HistorialDAO.getHistorialUsuario(DatosPrueba.EMAIL);

        assertFalse(lista.isEmpty());
        assertEquals(fecha, lista.get(0).getFecha(), "El mas reciente debe salir el primero");
    }

    @Test
    void guardarHistorialDeUsuarioQueNoExisteLanzaExcepcion() {
        HistorialDTO historial = new HistorialDTO();

        assertThrows(
                AccesoDatosException.class,
                () -> HistorialDAO.guardarHistorial(DatosPrueba.EMAIL_NO_EXISTE, historial));
    }

    @Test
    void historialDeUsuarioQueNoExisteEstaVacio() throws AccesoDatosException {
        List<HistorialDTO> lista = HistorialDAO.getHistorialUsuario(DatosPrueba.EMAIL_NO_EXISTE);

        assertTrue(lista.isEmpty());
    }
}
