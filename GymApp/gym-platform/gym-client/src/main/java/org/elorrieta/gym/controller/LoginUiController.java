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
import java.io.IOException;
import org.apache.commons.lang3.StringUtils;
import org.elorrieta.gym.model.Backup;
import org.elorrieta.gym.model.ConexionServidor;
import org.elorrieta.gym.model.EjecutarBackupUsuario;
import org.elorrieta.gym.model.Respuesta;
import org.elorrieta.gym.model.SesionUsuario;
import org.elorrieta.gym.ui.LoginUi;
import org.elorrieta.gym.utils.HashUtils;
import org.elorrieta.gym.utils.UiUtils;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gym.utils.enums.Pantalla;
import org.elorrieta.gymcommon.modelo.Login;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controlador de la pantalla de login.
 * Permite iniciar sesion online y offline usando el backup.
 */
public class LoginUiController extends BaseController implements KeyListener, IControladorActivable {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoginUiController.class.getName());

    private LoginUi ventana;
    private final ConexionServidor conexion = new ConexionServidor();

    /**
     * Crea el controlador y configura los botones y eventos del teclado.
     *
     * @param manager gestor de las pantallas
     * @param ventana pantalla de login
     */
    public LoginUiController(PanelManager manager, LoginUi ventana) {
        super(manager);
        this.ventana = ventana;

        addListeners(ventana.getBtnLogin(), Accion.LOGIN);
        addListeners(ventana.getBtnRegresar(), Accion.REGRESAR);
        addListeners(ventana.getBtnRegistro(), Accion.GOTO_REGISTRO);

        ventana.getTxtEmail().addKeyListener(this);
        ventana.getTxtContrasena().addKeyListener(this);
    }

    /**
     * Ejecuta la accion seleccionada por el usuario.
     *
     * @param comando accion que se quiere ejecutar
     */
    @Override
    protected void ejecutar(Accion comando) {
        switch (comando) {
            case LOGIN:
                login();
                break;

            case REGRESAR:
                manager.navegarLimpiandoHistorial(Pantalla.BIENVENIDA);
                break;

            case GOTO_REGISTRO:
                manager.navegarA(Pantalla.REGISTRO);
                break;

            default:
                break;
        }
    }

    /**
     * Comprueba los datos del login e intenta entrar con el servidor.
     * Si falla la conexion, intenta entrar usando el backup.
     */
    private void login() {
        String email = StringUtils.trim(ventana.getEmail());
        String contrasena = ventana.getContrasena();

        if (StringUtils.isBlank(email) || StringUtils.isEmpty(contrasena)) {
            UiUtils.mostrarWarning(ventana, Mensajes.CAMPOS_VACIOS);
        } else {
            Login datos = new Login(email, HashUtils.sha256(email, contrasena));
            Respuesta respuesta = conexion.login(datos);

            if (respuesta.isOk()) {
                entrarOnline(respuesta, datos.getContrasena());
            } else if (Mensajes.ERROR_CONEXION.getMsg().equals(respuesta.getError())) {
                entrarOffline(datos);
            } else {
                UiUtils.mostrarError(ventana, respuesta.getError());
            }
        }
    }

    /**
     * Guarda el usuario, inicia la sesion y abre la pantalla de workouts.
     *
     * @param respuesta respuesta recibida del servidor
     * @param hash contrasena cifrada del usuario
     */
    private void entrarOnline(Respuesta respuesta, String hash) {
        backupUsuario(respuesta.getUsuario(), hash);
        guardarSesion(respuesta);

        UiUtils.mostrarInfo(
                ventana, Mensajes.BIENVENIDA.getMsg(respuesta.getUsuario().getNombre()));

        manager.navegarA(Pantalla.WORKOUTS);

        LOGGER.info("Login in: {}", SesionUsuario.getInstancia().getUsuario().getEmail());
    }

    /**
     * Intenta iniciar sesion con los datos guardados en el backup.
     *
     * @param datos datos del login
     */
    private void entrarOffline(Login datos) {
        Usuario usuario = loginOffline(datos);

        if (usuario != null) {
            SesionUsuario.getInstancia().setUsuario(usuario);
            manager.navegarA(Pantalla.WORKOUTS);
        }
    }

    /**
     * Guarda el usuario conectado en la sesion actual.
     *
     * @param respuesta respuesta con los datos del usuario
     */
    private void guardarSesion(Respuesta respuesta) {
        SesionUsuario sesion = SesionUsuario.getInstancia();
        sesion.setUsuario(respuesta.getUsuario());

        LOGGER.debug("Logged user: {}", sesion.getUsuario().getEmail());
    }

    /**
     * Comprueba las credenciales usando el backup local.
     *
     * @param datos datos del login
     * @return usuario encontrado o null si no se puede iniciar sesion
     */
    private Usuario loginOffline(Login datos) {
        Usuario usuario = null;

        try {
            usuario = Backup.comprobarLogin(datos.getEmail(), datos.getContrasena());

            if (usuario != null) {
                UiUtils.mostrarInfo(ventana, Mensajes.BIENVENIDA_OFFLINE.getMsg(usuario.getNombre()));
            } else {
                UiUtils.mostrarError(ventana, Mensajes.CREDENCIALES_INVALIDAS);
            }
        } catch (IOException e) {
            LOGGER.error("Error reading the backup", e);
            UiUtils.mostrarError(ventana, Mensajes.ERROR_INESPERADO);
        }

        return usuario;
    }

    /**
     * Inicia el hilo que guarda el backup del usuario.
     *
     * @param usuario usuario que se va a guardar
     * @param hash contrasena cifrada del usuario
     */
    private void backupUsuario(Usuario usuario, String hash) {
        EjecutarBackupUsuario backupUsuario = new EjecutarBackupUsuario(usuario, hash);
        backupUsuario.start();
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
     * Permite iniciar sesion al pulsar Enter.
     *
     * @param e evento del teclado
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            login();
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

    /**
     * Se ejecuta cuando se muestra la pantalla de login.
     */
    @Override
    public void onMostrar() {}

    /**
     * Limpia los campos del login al salir de la pantalla.
     */
    @Override
    public void onOcultar() {
        ventana.clearData();
    }
}
