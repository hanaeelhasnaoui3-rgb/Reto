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

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

/** Clase que permite guardar y consultar el historial de entrenamientos de los usuarios en Firestore. */
public class HistorialDAO {

    /** Evita crear objetos de esta clase. */
    private HistorialDAO() {
        /* This utility class should not be instantiated */
    }

    /**
     * Guarda un entrenamiento en el historial de un usuario. Busca al usuario por su email y guarda los datos en la
     * subcoleccion historico.
     *
     * @param email email del usuario
     * @param dto datos del entrenamiento que se quiere guardar
     * @throws AccesoDatosException si el usuario no existe o falla el guardado
     */
    public static void guardarHistorial(String email, HistorialDTO dto) throws AccesoDatosException {

        try {
            Firestore db = FirebaseConfig.getFirestore();

            QuerySnapshot resultado = db.collection("usuarios")
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .get();

            if (resultado.isEmpty()) {
                throw new AccesoDatosException("Usuario no encontrado", null);
            }

            Map<String, Object> datos = new HashMap<>();
            datos.put("ejerciciosCompletados", dto.getEjerciciosCompletados());
            datos.put("estado", dto.getEstado());
            datos.put("fecha", dto.getFecha());
            datos.put("nivel", dto.getNivel());
            datos.put("nombreWorkout", dto.getNombreWorkout());
            datos.put("porcentajeCompletado", dto.getPorcentajeCompletado());
            datos.put("tiempoPrevisto", dto.getTiempoPrevisto());
            datos.put("tiempoReal", dto.getTiempoReal());

            datos.put("workoutId", dto.getWorkoutId());
            datos.put("totalEjercicios", dto.getTotalEjercicios());

            resultado
                    .getDocuments()
                    .get(0)
                    .getReference()
                    .collection("historico")
                    .document()
                    .set(datos)
                    .get();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Guardado interrumpido", e);

        } catch (ExecutionException e) {
            throw new AccesoDatosException("Error guardando historial", e);
        }
    }

    /**
     * Obtiene el historial de entrenamientos de un usuario. Busca al usuario por su email y carga los registros
     * ordenados por fecha de forma descendente.
     *
     * @param email email del usuario
     * @return lista de entrenamientos del historial
     * @throws AccesoDatosException si ocurre un error al consultar Firestore
     */
    public static List<HistorialDTO> getHistorialUsuario(String email) throws AccesoDatosException {

        List<HistorialDTO> historyList = new ArrayList<HistorialDTO>();

        try {
            Firestore firestore = FirebaseConfig.getFirestore();

            CollectionReference usuarios = firestore.collection("usuarios");

            Query query = usuarios.whereEqualTo("email", email).limit(1);

            ApiFuture<QuerySnapshot> querySnapshot = query.get();

            List<QueryDocumentSnapshot> docRefenrece = querySnapshot.get().getDocuments();

            if (!docRefenrece.isEmpty()) {
                QueryDocumentSnapshot usuario = docRefenrece.get(0);

                CollectionReference historico = usuario.getReference().collection("historico");

                ApiFuture<QuerySnapshot> consulta =
                        historico.orderBy("fecha", Query.Direction.DESCENDING).get();

                List<QueryDocumentSnapshot> registros = consulta.get().getDocuments();

                if (!registros.isEmpty()) {
                    for (QueryDocumentSnapshot registro : registros) {
                        historyList.add(registro.toObject(HistorialDTO.class));
                    }
                }
            }

        } catch (ExecutionException e) {
            throw new AccesoDatosException("Could not read the user " + email, e);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Interrupted while reading the user " + email, e);
        }

        return historyList;
    }
}
