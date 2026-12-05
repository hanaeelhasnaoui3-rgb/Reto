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

import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.UsuarioDao;

/**
 * Datos comunes de las pruebas de los DAO.
 *
 * <p>Las pruebas usan la Firestore real: necesitan internet y el fichero
 * firebase-credenciales.json en la carpeta gym-server.
 */
final class DatosPrueba {

    /** Usuario que solo usan las pruebas. */
    static final String EMAIL = "prueba.junit@gymapp.com";

    /** Nombre del usuario de prueba. */
    static final String NOMBRE = "Prueba";

    /** Email que no existe en Firestore. */
    static final String EMAIL_NO_EXISTE = "no.existe.junit@gymapp.com";

    /** Workout que existe en Firestore. Cambialo si en vuestra base no existe. */
    static final int WORKOUT_ID = 1;

    /** Ejercicio con series dentro de WORKOUT_ID. Cambialo si no existe. */
    static final int EJERCICIO_ID = 101;

    private DatosPrueba() {
        // Solo tiene constantes y metodos estaticos
    }

    /**
     * Crea el usuario de prueba si todavia no existe.
     *
     * @throws AccesoDatosException si falla Firestore
     */
    static void crearUsuarioPrueba() throws AccesoDatosException {
        UsuarioDao usuarioDao = new UsuarioDao();

        if (usuarioDao.buscarPorEmail(EMAIL) == null) {
            Usuario usuario = new Usuario(NOMBRE, "JUnit", EMAIL, "1234", "2000-01-01", 0);
            usuarioDao.insertar(usuario);
        }
    }
}
