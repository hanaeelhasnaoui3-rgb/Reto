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
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.SerieDao;
import org.junit.jupiter.api.Test;

/** Pruebas de SerieDao: series de un ejercicio. */
class SerieDaoTest {

    private final SerieDao serieDao = new SerieDao();

    @Test
    void obtenerSeriesLasDevuelveOrdenadasPorNumero() throws AccesoDatosException {
        List<Serie> series = serieDao.obtenerSeries(DatosPrueba.WORKOUT_ID, DatosPrueba.EJERCICIO_ID);

        assertFalse(series.isEmpty(), "No hay series: revisa WORKOUT_ID y EJERCICIO_ID en DatosPrueba");

        for (int i = 1; i < series.size(); i++) {
            assertTrue(series.get(i - 1).getNumero() <= series.get(i).getNumero());
        }
    }

    @Test
    void obtenerSeriesDeUnEjercicioQueNoExisteDevuelveListaVacia() throws AccesoDatosException {
        List<Serie> series = serieDao.obtenerSeries(9999, 9999);

        assertTrue(series.isEmpty());
    }
}
