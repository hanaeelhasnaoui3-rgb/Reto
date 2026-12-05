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
package org.elorrieta.gymserver.modelo.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

/** Clase que permite consultar las series de los ejercicios almacenadas en Firestore. */
public class SerieDao {

    /**
     * Obtiene las series de un ejercicio de un workout. Lee los datos de Firestore y devuelve las series ordenadas por
     * su numero.
     *
     * @param workoutId identificador del workout
     * @param ejercicioId identificador del ejercicio
     * @return lista de series del ejercicio
     * @throws AccesoDatosException si ocurre un error al consultar los datos
     */
    public List<Serie> obtenerSeries(int workoutId, int ejercicioId) throws AccesoDatosException {

        List<Serie> series = new ArrayList<Serie>();

        QuerySnapshot resultado;

        try {
            resultado = FirebaseConfig.getFirestore()
                    .collection("workouts")
                    .document(String.valueOf(workoutId))
                    .collection("ejercicios")
                    .document(String.valueOf(ejercicioId))
                    .collection("series")
                    .orderBy("numero")
                    .get()
                    .get();

            for (DocumentSnapshot documento : resultado.getDocuments()) {

                Serie serie = new Serie();

                Long numero = documento.getLong("numero");
                Long repeticiones = documento.getLong("repeticiones");
                Long tiempo = documento.getLong("tiempo");
                Long descanso = documento.getLong("tiempoDescanso");

                if (numero != null && repeticiones != null && tiempo != null && descanso != null) {

                    serie.setNumero(numero.intValue());
                    serie.setRepeticiones(repeticiones.intValue());
                    serie.setDuracionSegundos(tiempo.intValue());
                    serie.setDescansoSegundos(descanso.intValue());

                    String imagen = documento.getString("imagen");
                    serie.setImagen(imagen);

                    series.add(serie);
                }
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Error al consultar las series", e);

        } catch (ExecutionException e) {

            throw new AccesoDatosException("Error al consultar las series", e);
        }

        return series;
    }
}
