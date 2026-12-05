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
package org.elorrieta.gym.model;

import org.elorrieta.gymcommon.modelo.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SesionUsuario {
    private static final Logger LOGGER = LoggerFactory.getLogger(SesionUsuario.class.getName());
    private static SesionUsuario instanciaSesionUsuario;
    private Usuario usuario = null;
    private boolean backupDone = false;

    private SesionUsuario() {}

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * public access method to obtain only one instance of this class
     * @return
     */
    public static SesionUsuario getInstancia() {
        if (instanciaSesionUsuario == null) {
            instanciaSesionUsuario = new SesionUsuario();
        }

        return instanciaSesionUsuario;
    }

    /**
     * Logout user sesion
     */
    public void cerrarSesion() {
        if (usuario != null) {
            LOGGER.info("Log out: {}", usuario.getEmail());
            usuario = null;
            backupDone = false;
        }
    }

    public boolean isBackupDone() {
        return backupDone;
    }

    public void setBackupDone(boolean backupDone) {
        this.backupDone = backupDone;
    }
}
