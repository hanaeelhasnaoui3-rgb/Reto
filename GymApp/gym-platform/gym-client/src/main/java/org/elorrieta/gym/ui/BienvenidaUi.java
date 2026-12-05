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

import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BienvenidaUi extends JPanel {

    private static final long serialVersionUID = 1L;
    private JButton btnLogin;
    private JButton btnRegistro;

    /**
     * Create the panel.
     */
    public BienvenidaUi() {
        setLayout(new GridBagLayout());

        // LOGO
        GridBagConstraints gbcLogo = new GridBagConstraints();
        gbcLogo.insets = new Insets(0, 10, 10, 10);
        gbcLogo.gridx = 0;
        gbcLogo.gridy = 0;

        JLabel lblLogo = new JLabel("");
        ImageIcon iconoOriginal = new ImageIcon(BienvenidaUi.class.getResource("/images/logo.png"));
        Image imagenLogo = iconoOriginal.getImage().getScaledInstance(220, -1, Image.SCALE_SMOOTH);
        lblLogo.setIcon(new ImageIcon(imagenLogo));
        add(lblLogo, gbcLogo);

        // TITULO
        GridBagConstraints gbcTitulo = new GridBagConstraints();
        gbcTitulo.insets = new Insets(0, 10, 4, 10);
        gbcTitulo.gridx = 0;
        gbcTitulo.gridy = 1;

        JLabel lblTitulo = new JLabel("GymApp");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 40));
        add(lblTitulo, gbcTitulo);

        // LEMA
        GridBagConstraints gbcLema = new GridBagConstraints();
        gbcLema.insets = new Insets(0, 10, 30, 10);
        gbcLema.gridx = 0;
        gbcLema.gridy = 2;

        JLabel lblLema = new JLabel("Entrena, progresa, repite");
        lblLema.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(lblLema, gbcLema);

        // ENLACE LOGIN
        GridBagConstraints gbcBtnLogin = new GridBagConstraints();
        gbcBtnLogin.insets = new Insets(0, 10, 8, 10);
        gbcBtnLogin.gridx = 0;
        gbcBtnLogin.gridy = 3;

        btnLogin = new JButton("<html><u>Iniciar sesión</u></html>");
        btnLogin.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btnLogin.setBorderPainted(false);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(btnLogin, gbcBtnLogin);

        // ENLACE REGISTRO
        GridBagConstraints gbcBtnRegistro = new GridBagConstraints();
        gbcBtnRegistro.insets = new Insets(0, 10, 8, 10);
        gbcBtnRegistro.gridx = 0;
        gbcBtnRegistro.gridy = 4;

        btnRegistro = new JButton("<html><u>Crear cuenta</u></html>");
        btnRegistro.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btnRegistro.setBorderPainted(false);
        btnRegistro.setContentAreaFilled(false);
        btnRegistro.setFocusPainted(false);
        btnRegistro.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(btnRegistro, gbcBtnRegistro);
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }

    public JButton getBtnRegistro() {
        return btnRegistro;
    }
}
