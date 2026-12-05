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
import org.elorrieta.gym.ui.BienvenidaUi;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Pantalla;

/**
 * Controlador de la pantalla de bienvenida.
 * Gestiona los botones de login y registro
 * y permite navegar a sus pantallas.
 */
public class BienvenidaUiController extends BaseController implements ActionListener {
    public BienvenidaUiController(PanelManager manager, BienvenidaUi ventana) {
        super(manager);
        addListeners(ventana.getBtnLogin(), Accion.LOGIN);
        addListeners(ventana.getBtnRegistro(), Accion.REGISTRO);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void ejecutar(Accion comando) {
        switch (comando) {
            case LOGIN:
                manager.navegarA(Pantalla.LOGIN);
                break;

            case REGISTRO:
                manager.navegarA(Pantalla.REGISTRO);
                break;

            default:
                break;
        }
    }
}
