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
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

/** Clase que permite consultar los ejercicios de un workout almacenados en Firestore. */
public class EjercicioDao {

    /**
     * Obtiene los ejercicios de un workout desde Firestore. Lee los datos de cada ejercicio y los guarda en una lista.
     *
     * @param workoutId identificador del workout
     * @return lista de ejercicios del workout
     * @throws AccesoDatosException si ocurre un error al consultar los datos
     */
    public List<Ejercicio> listarEjercicios(String workoutId) throws AccesoDatosException {

        List<Ejercicio> ejercicios = new ArrayList<>();

        try {

            Firestore db = FirebaseConfig.getFirestore();

            // Accede a la subcoleccion de ejercicios del workout
            QuerySnapshot resultado = db.collection("workouts")
                    .document(workoutId)
                    .collection("ejercicios")
                    .get()
                    .get();

            for (DocumentSnapshot documento : resultado.getDocuments()) {

                Ejercicio ejercicio = new Ejercicio();

                // Convierte el ID del documento a int
                ejercicio.setId(Integer.parseInt(documento.getId()));

                // Obtiene los datos del ejercicio
                ejercicio.setNombre(documento.getString("nombre"));
                ejercicio.setDescripcion(documento.getString("descripcion"));
                ejercicio.setImagen(documento.getString("imagen"));

                // Comprueba si el ejercicio tiene tiempo
                Long tiempo = documento.getLong("tiempo");

                if (tiempo != null) {
                    ejercicio.setTiempo(tiempo.intValue());
                }

                ejercicios.add(ejercicio);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new AccesoDatosException("Error al consultar los ejercicios", e);

        } catch (ExecutionException e) {

            throw new AccesoDatosException("Error al consultar los ejercicios", e);

        } catch (NumberFormatException e) {

            throw new AccesoDatosException("El ID de un ejercicio no es numérico", e);
        }

        return ejercicios;
    }
}
