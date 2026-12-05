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
package org.elorrieta.gym.ui;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToolBar;

public class CabeceraUi extends JPanel {

    private JToolBar toolBar;
    private JButton btnPerfil;
    private JButton btnHistorico;
    private JButton btnAtras;

    public CabeceraUi() {
        setLayout(new BorderLayout());

        toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JLabel lblTitulo = new JLabel("GymApp");
        toolBar.add(lblTitulo);

        toolBar.addSeparator();
        toolBar.add(javax.swing.Box.createHorizontalGlue());

        btnPerfil = new JButton("Perfil");
        btnHistorico = new JButton("Historique");
        btnAtras = new JButton("Atrás");

        toolBar.add(btnPerfil);
        toolBar.add(btnHistorico);
        toolBar.add(btnAtras);

        add(toolBar, BorderLayout.NORTH);
    }

    public JButton getBtnPerfil() {
        return btnPerfil;
    }

    public JButton getBtnHistorico() {
        return btnHistorico;
    }

    public JButton getBtnAtras() {
        return btnAtras;
    }
}
