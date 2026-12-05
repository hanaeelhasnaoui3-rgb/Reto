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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.FirebaseConfig;
import org.elorrieta.gymserver.modelo.dao.UsuarioDao;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Pruebas de UsuarioDao: buscar, insertar y actualizar. */
class UsuarioDaoTest {

    private final UsuarioDao usuarioDao = new UsuarioDao();

    /**
     * Antes de todas las pruebas, crea el usuario de prueba si no existe.
     *
     * @throws AccesoDatosException si falla Firestore
     */
    @BeforeAll
    static void prepararDatos() throws AccesoDatosException {
        DatosPrueba.crearUsuarioPrueba();
    }

    //Encuentra a : prueba.junit@gymapp.com
    @Test
    void buscarPorEmailDevuelveElUsuario() throws AccesoDatosException {
        Usuario usuario = usuarioDao.buscarPorEmail(DatosPrueba.EMAIL);

        assertNotNull(usuario, "El usuario de prueba deberia existir");
        assertEquals(DatosPrueba.EMAIL, usuario.getEmail());
    }

    //Un email que no existe devuelve null
    @Test
    void buscarPorEmailQueNoExisteDevuelveNull() throws AccesoDatosException {
        Usuario usuario = usuarioDao.buscarPorEmail(DatosPrueba.EMAIL_NO_EXISTE);

        assertNull(usuario);
    }

    //insertar devuelve un id, y después borra ese usuario
    @Test
    void insertarDevuelveElIdDelDocumento() throws Exception {
        Usuario nuevo = new Usuario("Nuevo", "JUnit", "nuevo.junit@gymapp.com", "1234", "2000-01-01", 0);

        String id = usuarioDao.insertar(nuevo);

        assertNotNull(id);
        assertFalse(id.isEmpty());

        // Limpieza: el DAO no tiene metodo de borrar, asi que se borra aqui
        FirebaseConfig.getFirestore().collection("usuarios").document(id).delete().get();
    }

    //Cambia el nombre y lo deja otra vez como Prueba
    @Test
    void actualizarCambiaElNombre() throws AccesoDatosException {
        Map<String, Object> cambios = new HashMap<>();
        cambios.put("nombre", "Nombre cambiado");

        boolean actualizado = usuarioDao.actualizar(DatosPrueba.EMAIL, cambios);

        assertTrue(actualizado);
        assertEquals("Nombre cambiado", usuarioDao.buscarPorEmail(DatosPrueba.EMAIL).getNombre());

        // Deja el nombre como estaba
        cambios.put("nombre", DatosPrueba.NOMBRE);
        usuarioDao.actualizar(DatosPrueba.EMAIL, cambios);
    }

    //Con un email que no existe devuelve false
    @Test
    void actualizarEmailQueNoExisteDevuelveFalse() throws AccesoDatosException {
        Map<String, Object> cambios = new HashMap<>();
        cambios.put("nombre", "Nadie");

        boolean actualizado = usuarioDao.actualizar(DatosPrueba.EMAIL_NO_EXISTE, cambios);

        assertFalse(actualizado);
    }
}
