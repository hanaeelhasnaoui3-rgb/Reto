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

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import org.elorrieta.gym.utils.enums.Accion;

/**
 * Base class for the screen controllers. It saves the {@link PanelManager},
 * links the buttons to an {@link Accion} and passes each click to
 * {@link #ejecutar(Accion)}, which every controller writes with its own
 * actions.
 */
public abstract class BaseController implements ActionListener {
    protected final PanelManager manager;

    protected BaseController(PanelManager manager) {
        this.manager = manager;
    }

    protected void addListeners(JButton btn, Accion comando) {
        btn.setActionCommand(comando.toString());
        btn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Accion comando = Accion.valueOf(e.getActionCommand());
        ejecutar(comando);
    }

    /**
     * Does what the controller must do for each action. Every controller writes its
     * own version, usually with a switch.
     *
     * @param comando the action to execute
     */
    protected abstract void ejecutar(Accion comando);
}
