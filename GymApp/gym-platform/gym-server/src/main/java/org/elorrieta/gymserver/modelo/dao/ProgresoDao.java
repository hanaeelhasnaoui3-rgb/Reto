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
import com.google.cloud.firestore.QueryDocumentSnapshot;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

/** Clase que permite guardar y consultar el progreso actual de los usuarios en Firestore. */
public class ProgresoDao {

    private static final String COLECCION = "usuarios";
    private static final String SUBCOLECCION = "progreso";
    private static final String DOCUMENTO = "sesionActual";

    /**
     * Obtiene la sesion actual de un usuario desde Firestore. Busca al usuario por su email y consulta su progreso
     * guardado.
     *
     * @param email email del usuario
     * @return sesion actual del usuario o null si no existe
     * @throws AccesoDatosException si ocurre un error al consultar los datos
     */
    public SesionActual obtenerProgreso(String email) throws AccesoDatosException {

        SesionActual sesion = null;

        try {
            List<QueryDocumentSnapshot> documentos = FirebaseConfig.getFirestore()
                    .collection(COLECCION)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .get()
                    .getDocuments();

            if (!documentos.isEmpty()) {

                DocumentSnapshot documento = documentos
                        .get(0)
                        .getReference()
                        .collection(SUBCOLECCION)
                        .document(DOCUMENTO)
                        .get()
                        .get();

                if (documento.exists()) {
                    sesion = documento.toObject(SesionActual.class);
                }
            }

        } catch (ExecutionException e) {
            throw new AccesoDatosException("Could not read progress for user " + email, e);

        } catch (InterruptedException e) {
            throw new AccesoDatosException("Interrupted while reading progress for user " + email, e);
        }

        return sesion;
    }

    /**
     * Guarda la sesion actual de un usuario en Firestore. Busca al usuario por su email y guarda su progreso en el
     * documento sesionActual.
     *
     * @param email email del usuario
     * @param sesion datos del progreso que se quiere guardar
     * @throws AccesoDatosException si ocurre un error al guardar los datos
     */
    public void guardarProgreso(String email, SesionActual sesion) throws AccesoDatosException {

        try {
            List<QueryDocumentSnapshot> documentos = FirebaseConfig.getFirestore()
                    .collection(COLECCION)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .get()
                    .getDocuments();

            if (!documentos.isEmpty()) {

                documentos
                        .get(0)
                        .getReference()
                        .collection(SUBCOLECCION)
                        .document(DOCUMENTO)
                        .set(sesion)
                        .get();
            }

        } catch (ExecutionException e) {
            throw new AccesoDatosException("Error al guardar el progreso", e);

        } catch (InterruptedException e) {
            throw new AccesoDatosException("Guardado interrumpido", e);
        }
    }
}
