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
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymcommon.modelo.Workout;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

public class WorkoutDao {

    private static final int TODOS_LOS_NIVELES = Integer.MAX_VALUE;

    /**
     * Obtener catalogo completo de los workouts
     *
     * @return
     * @throws AccesoDatosException
     */
    public Workouts listarCatalogoCompleto() throws AccesoDatosException {
        Workouts catalogo = listarWorkouts(TODOS_LOS_NIVELES);
        SerieDao serieDao = new SerieDao();

        for (Workout workout : catalogo.getWorkouts()) {
            int workoutId = Integer.parseInt(workout.getId());

            for (Ejercicio ejercicio : workout.getEjercicios()) {
                List<Serie> series = serieDao.obtenerSeries(workoutId, ejercicio.getId());
                ejercicio.setSeries(series);
            }
        }

        return catalogo;
    }

    public Workouts listarWorkouts(int nivelUsuario) throws AccesoDatosException {
        Workouts workouts = new Workouts();
        try {
            Firestore db = FirebaseConfig.getFirestore();

            QuerySnapshot resultado = db.collection("workouts")
                    .whereLessThanOrEqualTo("nivel", nivelUsuario)
                    .get()
                    .get();
            for (DocumentSnapshot documento : resultado.getDocuments()) {
                Workout workout = new Workout();
                workout.setId(documento.getId());

                workout.setNombre(documento.getString("nombre"));
                workout.setDescripcion(documento.getString("descripcion"));
                workout.setVideoUrl(documento.getString("videoUrl"));

                Long nivel = documento.getLong("nivel");
                workout.setNivel(nivel.intValue());

                QuerySnapshot resultadoEjercicios =
                        documento.getReference().collection("ejercicios").get().get();

                List<Ejercicio> ejercicios = new ArrayList<>();

                for (DocumentSnapshot docEjercicio : resultadoEjercicios.getDocuments()) {

                    Ejercicio ejercicio = new Ejercicio();

                    Long id = docEjercicio.getLong("id");
                    if (id != null) {
                        ejercicio.setId(id.intValue());
                    } else {
                        System.out.println("Ejercicio sin campo id: " + docEjercicio.getId());
                    }

                    ejercicio.setNombre(docEjercicio.getString("nombre"));

                    ejercicio.setDescripcion(docEjercicio.getString("descripcion"));

                    ejercicio.setImagen(docEjercicio.getString("imagen"));

                    Long tiempo = docEjercicio.getLong("tiempo");
                    ejercicio.setTiempo(tiempo != null ? tiempo.intValue() : 0);

                    ejercicios.add(ejercicio);
                }

                workout.setEjercicios(ejercicios);

                workouts.addWorkout(workout);
            }

            return workouts;

        } catch (InterruptedException | ExecutionException e) {
            throw new AccesoDatosException("Error al consultar los workouts", e);
        }
    }
}
