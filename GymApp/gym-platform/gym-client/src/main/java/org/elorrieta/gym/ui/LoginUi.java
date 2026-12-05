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

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.elorrieta.gym.ui.theme.UiFonts;
import org.elorrieta.gym.ui.theme.UiSizes;

public class LoginUi extends JPanel {

    private static final long serialVersionUID = 1L;

    private JButton btnRegresar;
    private JButton btnLogin;

    private JPasswordField txtContrasena;
    private JLabel lblContrasena;
    private JTextField txtEmail;
    private JButton btnRegistro;
    /**
     * Create the panel.
     */
    public LoginUi() {
        setLayout(new GridBagLayout());

        // LOGO
        GridBagConstraints gbcLogo = new GridBagConstraints();
        gbcLogo.gridx = 0;
        gbcLogo.gridy = 0;
        gbcLogo.gridwidth = 2;
        gbcLogo.insets = new Insets(10, 10, 5, 10);
        gbcLogo.anchor = GridBagConstraints.CENTER;

        JLabel lblLogo = new JLabel();

        ImageIcon iconoOriginal = new ImageIcon(LoginUi.class.getResource("/images/logo.png"));

        Image imagenLogo = iconoOriginal.getImage().getScaledInstance(120, -1, Image.SCALE_SMOOTH);

        lblLogo.setIcon(new ImageIcon(imagenLogo));
        add(lblLogo, gbcLogo);

        // BOTON REGRESAR
        GridBagConstraints gbcBtnRegresar = new GridBagConstraints();
        gbcBtnRegresar.insets = new Insets(8, 10, 8, 10);
        gbcBtnRegresar.fill = GridBagConstraints.HORIZONTAL;
        gbcBtnRegresar.gridx = 0;
        gbcBtnRegresar.gridy = 0;

        btnRegresar = new JButton("Atrás");
        btnRegresar.setFont(UiFonts.BUTTON);
        btnRegresar.setPreferredSize(UiSizes.BUTTON_MEDIUM);
        add(btnRegresar, gbcBtnRegresar);

        // TITULO
        GridBagConstraints gbcTitulo = new GridBagConstraints();
        gbcTitulo.insets = new Insets(8, 10, 16, 10);
        gbcTitulo.fill = GridBagConstraints.HORIZONTAL;
        gbcTitulo.gridx = 0;
        gbcTitulo.gridy = 1;
        gbcTitulo.gridwidth = 2;
        gbcTitulo.anchor = GridBagConstraints.CENTER;

        JLabel lblTitulo = new JLabel("LOGIN", JLabel.CENTER);
        lblTitulo.setFont(UiFonts.TITLE);
        add(lblTitulo, gbcTitulo);

        // Email
        GridBagConstraints gbcLblNombre = new GridBagConstraints();
        gbcLblNombre.insets = new Insets(8, 10, 8, 10);
        gbcLblNombre.fill = GridBagConstraints.HORIZONTAL;
        gbcLblNombre.gridx = 0;
        gbcLblNombre.gridy = 2;

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(UiFonts.BODY);
        add(lblEmail, gbcLblNombre);

        GridBagConstraints gbcTxtEmail = new GridBagConstraints();
        gbcTxtEmail.insets = new Insets(8, 10, 8, 10);
        gbcTxtEmail.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtEmail.gridx = 1;
        gbcTxtEmail.gridy = 2;

        txtEmail = new JTextField(20);
        add(txtEmail, gbcTxtEmail);

        // CONTRASEÑA
        GridBagConstraints gbcLblContrasena = new GridBagConstraints();
        gbcLblContrasena.insets = new Insets(8, 10, 8, 10);
        gbcLblContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcLblContrasena.gridx = 0;
        gbcLblContrasena.gridy = 3;

        lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(UiFonts.BODY);
        add(lblContrasena, gbcLblContrasena);

        GridBagConstraints gbcTxtContrasena = new GridBagConstraints();
        gbcTxtContrasena.insets = new Insets(8, 10, 8, 10);
        gbcTxtContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtContrasena.gridx = 1;
        gbcTxtContrasena.gridy = 3;

        txtContrasena = new JPasswordField(20);
        add(txtContrasena, gbcTxtContrasena);

        // BOTON LOGIN
        GridBagConstraints gbc_btnLogin = new GridBagConstraints();
        gbc_btnLogin.insets = new Insets(8, 10, 8, 10);
        gbc_btnLogin.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnLogin.gridx = 1;
        gbc_btnLogin.gridy = 4;

        btnLogin = new JButton("Login");
        btnLogin.setFont(UiFonts.BUTTON);
        btnLogin.setPreferredSize(UiSizes.BUTTON_MEDIUM);
        add(btnLogin, gbc_btnLogin);

        // SEPARACIÓN ANTES DEL REGISTRO
        GridBagConstraints gbcSeparacion = new GridBagConstraints();
        gbcSeparacion.gridx = 0;
        gbcSeparacion.gridy = 6;
        gbcSeparacion.gridwidth = 2;
        gbcSeparacion.insets = new Insets(12, 10, 4, 10);

        JLabel lblPreguntaRegistro = new JLabel("¿Todavía no tienes una cuenta?");

        lblPreguntaRegistro.setFont(UiFonts.SMALL);
        add(lblPreguntaRegistro, gbcSeparacion);

        // ENLACE REGISTRO
        GridBagConstraints gbcBtnRegistro = new GridBagConstraints();
        gbcBtnRegistro.gridx = 0;
        gbcBtnRegistro.gridy = 7;
        gbcBtnRegistro.gridwidth = 2;
        gbcBtnRegistro.insets = new Insets(0, 10, 12, 10);
        gbcBtnRegistro.anchor = GridBagConstraints.CENTER;

        btnRegistro = new JButton("<html><u>Crear cuenta</u></html>");
        btnRegistro.setFont(UiFonts.BUTTON);
        btnRegistro.setBorderPainted(false);
        btnRegistro.setContentAreaFilled(false);
        btnRegistro.setFocusPainted(false);
        btnRegistro.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));

        add(btnRegistro, gbcBtnRegistro);
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public String getContrasena() {
        return new String(txtContrasena.getPassword());
    }

    public String getEmail() {
        return txtEmail.getText();
    }

    public JButton getBtnRegistro() {
        return btnRegistro;
    }

    public JPasswordField getTxtContrasena() {
        return txtContrasena;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    /**
     * clear al data
     */
    public void clearData() {
        txtEmail.setText("");
        txtContrasena.setText("");
    }
}
