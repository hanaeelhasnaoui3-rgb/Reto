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
package org.elorrieta.gym.controller;

import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.elorrieta.gym.model.ActualizarPerfil;
import org.elorrieta.gym.model.ConexionServidor;
import org.elorrieta.gym.model.Respuesta;
import org.elorrieta.gym.model.SesionUsuario;
import org.elorrieta.gym.ui.PerfilUi;
import org.elorrieta.gym.utils.HashUtils;
import org.elorrieta.gym.utils.UiUtils;
import org.elorrieta.gym.utils.ValidacionUtils;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gymcommon.modelo.Usuario;

/**
 * Controlador de la pantalla de perfil.
 * Permite mostrar y modificar los datos del usuario.
 */
public class PerfilUiController extends BaseController implements ActionListener, IControladorActivable {

    private PerfilUi ventana;
    private Usuario usuario;
    private final ConexionServidor conexion = new ConexionServidor();

    /**
     * Crea el controlador y configura los botones de la pantalla.
     *
     * @param manager gestor de las pantallas
     * @param ventana pantalla de perfil
     */
    public PerfilUiController(PanelManager manager, PerfilUi ventana) {
        super(manager);
        this.ventana = ventana;

        addListeners(ventana.getBtnGuardar(), Accion.GUARDAR);
        addListeners(ventana.getBtnVolver(), Accion.REGRESAR);
    }

    /**
     * Guarda el usuario que ha iniciado sesion.
     *
     * @param usuario usuario conectado
     */
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * Carga los datos del usuario cuando se muestra la pantalla.
     */
    @Override
    public void onMostrar() {
        usuario = SesionUsuario.getInstancia().getUsuario();
        cargarDatosUsuario();
    }

    /**
     * Muestra los datos del usuario en la pantalla de perfil.
     * Si la fecha no es correcta, muestra un mensaje de error.
     */
    private void cargarDatosUsuario() {
        if (usuario != null && usuario.getFechaNacimiento() != null) {
            try {
                ventana.mostrarDatos(
                        usuario.getEmail(),
                        usuario.getNombre(),
                        usuario.getApellidos(),
                        LocalDate.parse(usuario.getFechaNacimiento()),
                        usuario.getNivel());

            } catch (DateTimeParseException e) {
                UiUtils.mostrarError(ventana, Mensajes.ERROR_FECHA_NACIMIENTO_INVALIDA);
            }
        }
    }

    /**
     * Ejecuta la accion seleccionada por el usuario.
     *
     * @param comando accion que se quiere ejecutar
     */
    @Override
    protected void ejecutar(Accion comando) {
        switch (comando) {
            case GUARDAR:
                actualizarPerfil();
                break;

            case REGRESAR:
                manager.regresar();
                break;

            default:
                break;
        }
    }

    /**
     * Valida los datos y envia los cambios del perfil al servidor.
     * Si se guardan correctamente, actualiza el usuario de la sesion.
     */
    private void actualizarPerfil() {
        String error = validarDatosPerfil();

        if (error != null) {
            UiUtils.mostrarWarning(ventana, error);
        } else if (usuario != null) {
            String nueva = ventana.getNuevaContrasena();

            String hash = nueva.isEmpty() ? null : HashUtils.sha256(usuario.getEmail(), nueva);

            ActualizarPerfil datos = new ActualizarPerfil(
                    usuario.getEmail(),
                    ventana.getNombre(),
                    ventana.getApellidos(),
                    ventana.getFechaNacimiento().toString(),
                    hash);

            Respuesta respuesta = conexion.actualizarPerfil(datos);

            if (respuesta.isOk()) {
                usuario = respuesta.getUsuario();
                SesionUsuario.getInstancia().setUsuario(usuario);
                ventana.limpiarContrasenas();
                onMostrar();
                UiUtils.mostrarInfo(ventana, Mensajes.PERFIL_ACTUALIZADO);
            } else {
                UiUtils.mostrarError(ventana, respuesta.getError());
            }
        }
    }

    /**
     * Comprueba los datos del perfil y la nueva contrasena si se ha escrito.
     *
     * @return mensaje de error o null si los datos son correctos
     */
    private String validarDatosPerfil() {
        String nueva = ventana.getNuevaContrasena();
        String repetida = ventana.getRepetirContrasena();

        String error = ValidacionUtils.validarNombre(ventana.getNombre());

        if (error == null) {
            error = ValidacionUtils.validarApellidos(ventana.getApellidos());
        }

        if (error == null) {
            error = ValidacionUtils.validarFechaNacimiento(ventana.getFechaNacimiento());
        }

        if (error == null && !nueva.isEmpty()) {
            error = ValidacionUtils.validarContrasena(nueva);

            if (error == null) {
                error = ValidacionUtils.validarContrasenasIguales(nueva, repetida);
            }
        }

        return error;
    }
}
