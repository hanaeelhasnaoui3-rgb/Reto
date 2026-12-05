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

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import org.apache.commons.lang3.StringUtils;
import org.elorrieta.gym.model.ConexionServidor;
import org.elorrieta.gym.model.Respuesta;
import org.elorrieta.gym.ui.RegistroUi;
import org.elorrieta.gym.utils.HashUtils;
import org.elorrieta.gym.utils.UiUtils;
import org.elorrieta.gym.utils.ValidacionUtils;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gym.utils.enums.Pantalla;
import org.elorrieta.gymcommon.modelo.Registro;

/**
 * Controlador de la pantalla de registro.
 * Permite validar los datos y registrar un usuario nuevo.
 */
public class RegistroUiController extends BaseController implements KeyListener {

    private final RegistroUi ventana;
    private final ConexionServidor conexion = new ConexionServidor();

    /**
     * Crea el controlador y configura los botones de registro.
     *
     * @param manager gestor de las pantallas
     * @param ventana pantalla de registro
     */
    public RegistroUiController(PanelManager manager, RegistroUi ventana) {
        super(manager);
        this.ventana = ventana;
        addListeners(ventana.getBtnRegistrar(), Accion.REGISTRO);
        addListeners(ventana.getBtnRegresar(), Accion.REGRESAR);
    }

    /**
     * Ejecuta la accion seleccionada por el usuario.
     *
     * @param comando accion que se quiere ejecutar
     */
    @Override
    protected void ejecutar(Accion comando) {
        switch (comando) {
            case REGISTRO:
                registrar();
                break;
            case REGRESAR:
                manager.regresar();
                break;
            default:
                break;
        }
    }

    /**
     * Valida los datos y envia el registro al servidor.
     * Muestra un mensaje segun el resultado.
     */
    private void registrar() {
        String error = validar();

        if (error == null) {
            String email = StringUtils.trim(ventana.getEmail());
            Registro registro = new Registro(
                    StringUtils.trim(ventana.getNombres()),
                    StringUtils.trim(ventana.getApellidos()),
                    email,
                    HashUtils.sha256(email, ventana.getContrasena()),
                    ventana.getFechaNacimiento().toString());

            Respuesta respuesta = conexion.registrar(registro);

            if (respuesta.isOk()) {
                UiUtils.mostrarInfo(ventana, Mensajes.REGISTRO_EXITOSO);
                manager.regresar();
                manager.navegarA(Pantalla.LOGIN);
            } else {
                UiUtils.mostrarError(ventana, respuesta.getError());
            }
        } else {
            UiUtils.mostrarWarning(ventana, error);
        }
    }

    /**
     * Comprueba los datos del formulario de registro.
     * Devuelve el primer error encontrado.
     *
     * @return mensaje de error o null si los datos son correctos
     */
    private String validar() {
        String error = ValidacionUtils.validarNombre(ventana.getNombres());

        if (error == null) {
            error = ValidacionUtils.validarApellidos(ventana.getApellidos());
        }
        if (error == null) {
            error = ValidacionUtils.validarEmail(ventana.getEmail());
        }
        if (error == null) {
            error = ValidacionUtils.validarContrasena(ventana.getContrasena());
        }
        if (error == null) {
            error = ValidacionUtils.validarContrasenasIguales(ventana.getContrasena(), ventana.getRepetirContrasena());
        }
        if (error == null) {
            error = ValidacionUtils.validarFechaNacimiento(ventana.getFechaNacimiento());
        }

        return error;
    }

    /**
     * Se ejecuta cuando se escribe un caracter.
     *
     * @param e evento del teclado
     */
    @Override
    public void keyTyped(KeyEvent e) {
        // No se utiliza
    }

    /**
     * Permite registrar al usuario al pulsar Enter.
     *
     * @param e evento del teclado
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            registrar();
        }
    }

    /**
     * Se ejecuta cuando se suelta una tecla.
     *
     * @param e evento del teclado
     */
    @Override
    public void keyReleased(KeyEvent e) {
        // No se utiliza
    }
}
