package org.elorrieta.gymserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.dao.UsuarioDao;
import org.junit.jupiter.api.Test;

/** Comprueba que DatosPrueba crea el usuario de prueba en Firestore. */
class DatosPruebaTest {

    @Test
    void crearUsuarioPruebaLoGuardaEnFirestore() throws AccesoDatosException {
        DatosPrueba.crearUsuarioPrueba();

        Usuario usuario = new UsuarioDao().buscarPorEmail(DatosPrueba.EMAIL);

        assertNotNull(usuario, "El usuario de prueba no se ha creado");
        assertEquals(DatosPrueba.NOMBRE, usuario.getNombre());
    }
}