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

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;

/** Reads and saves users in the "usuarios" collection. */
public class UsuarioDao {

    private static final String COLECCION = "usuarios";

    /**
     * Returns the user with that email
     *
     * @param email the email
     * @return Usuario
     * @throws AccesoDatosException
     */
    public Usuario buscarPorEmail(String email) throws AccesoDatosException {
        Usuario usuario = null;
        try {
            List<QueryDocumentSnapshot> documentos = FirebaseConfig.getFirestore()
                    .collection(COLECCION)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .get()
                    .getDocuments();

            if (!documentos.isEmpty()) {
                usuario = documentos.get(0).toObject(Usuario.class);
            }

        } catch (ExecutionException e) {
            throw new AccesoDatosException("Could not read the user " + email, e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Interrupted while reading the user " + email, e);
        }
        return usuario;
    }

    /** Saves a new user and returns the id Firestore gave it. */
    public String insertar(Usuario usuario) throws AccesoDatosException {
        String id;
        try {
            id = FirebaseConfig.getFirestore()
                    .collection(COLECCION)
                    .add(usuario)
                    .get()
                    .getId();
        } catch (ExecutionException e) {
            throw new AccesoDatosException("Could not save the user " + usuario.getEmail(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Interrupted while saving the user " + usuario.getEmail(), e);
        }

        return id;
    }

    public boolean actualizar(String email, Map<String, Object> cambios) throws AccesoDatosException {
        boolean actualizado = false;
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
                        .set(cambios, SetOptions.merge())
                        .get();
                actualizado = true;
            }
        } catch (ExecutionException e) {
            throw new AccesoDatosException("No se pudo actualizar el usuario " + email, e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AccesoDatosException("Interrumpido mientras se actualizaba el usuario " + email, e);
        }

        return actualizado;
    }
}
