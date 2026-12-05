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

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.elorrieta.gym.ui.theme.UiFonts;
import org.elorrieta.gym.ui.theme.UiSizes;

public class RegistroUi extends JPanel {

    private static final long serialVersionUID = 1L;

    private JButton btnRegresar;
    private JButton btnRegistrar;

    private DatePicker pckFechaNacimiento;
    private JPasswordField txtContrasena;
    private JPasswordField txtRepetirContrasena;
    private JTextField txtEmail;
    private JTextField txtApellidos;
    private JTextField txtNombre;

    public RegistroUi() {
        setLayout(new GridBagLayout());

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
        gbcTitulo.insets = new Insets(8, 10, 24, 10);
        gbcTitulo.fill = GridBagConstraints.HORIZONTAL;
        gbcTitulo.gridx = 0;
        gbcTitulo.gridy = 1;
        gbcTitulo.gridwidth = 2;
        gbcTitulo.anchor = GridBagConstraints.CENTER;

        JLabel lblTitulo = new JLabel("Registro", JLabel.CENTER);
        lblTitulo.setFont(UiFonts.TITLE);
        add(lblTitulo, gbcTitulo);

        // NOMBRE
        GridBagConstraints gbcLblNombre = new GridBagConstraints();
        gbcLblNombre.insets = new Insets(8, 10, 8, 10);
        gbcLblNombre.fill = GridBagConstraints.HORIZONTAL;
        gbcLblNombre.gridx = 0;
        gbcLblNombre.gridy = 2;

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(UiFonts.BODY);
        add(lblNombre, gbcLblNombre);

        GridBagConstraints gbcTxtNombre = new GridBagConstraints();
        gbcTxtNombre.insets = new Insets(8, 10, 8, 10);
        gbcTxtNombre.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtNombre.gridx = 1;
        gbcTxtNombre.gridy = 2;

        txtNombre = new JTextField(20);
        add(txtNombre, gbcTxtNombre);

        // APELLIDOS
        GridBagConstraints gbcLblApellidos = new GridBagConstraints();
        gbcLblApellidos.insets = new Insets(8, 10, 8, 10);
        gbcLblApellidos.fill = GridBagConstraints.HORIZONTAL;
        gbcLblApellidos.gridx = 0;
        gbcLblApellidos.gridy = 3;

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setFont(UiFonts.BODY);
        add(lblApellidos, gbcLblApellidos);

        GridBagConstraints gbcTxtApellidos = new GridBagConstraints();
        gbcTxtApellidos.insets = new Insets(8, 10, 8, 10);
        gbcTxtApellidos.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtApellidos.gridx = 1;
        gbcTxtApellidos.gridy = 3;

        txtApellidos = new JTextField(20);
        add(txtApellidos, gbcTxtApellidos);

        // EMAIL
        GridBagConstraints gbcLblEmail = new GridBagConstraints();
        gbcLblEmail.insets = new Insets(8, 10, 8, 10);
        gbcLblEmail.fill = GridBagConstraints.HORIZONTAL;
        gbcLblEmail.gridx = 0;
        gbcLblEmail.gridy = 4;

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(UiFonts.BODY);
        add(lblEmail, gbcLblEmail);

        GridBagConstraints gbcTxtEmail = new GridBagConstraints();
        gbcTxtEmail.insets = new Insets(8, 10, 8, 10);
        gbcTxtEmail.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtEmail.gridx = 1;
        gbcTxtEmail.gridy = 4;

        txtEmail = new JTextField(20);
        add(txtEmail, gbcTxtEmail);

        // CONTRASEÑA
        GridBagConstraints gbcLblContrasena = new GridBagConstraints();
        gbcLblContrasena.insets = new Insets(8, 10, 8, 10);
        gbcLblContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcLblContrasena.gridx = 0;
        gbcLblContrasena.gridy = 5;

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(UiFonts.BODY);
        add(lblContrasena, gbcLblContrasena);

        GridBagConstraints gbcTxtContrasena = new GridBagConstraints();
        gbcTxtContrasena.insets = new Insets(8, 10, 8, 10);
        gbcTxtContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtContrasena.gridx = 1;
        gbcTxtContrasena.gridy = 5;

        txtContrasena = new JPasswordField(20);
        add(txtContrasena, gbcTxtContrasena);

        // REPETIR CONTRASEÑA
        GridBagConstraints gbcLblRepetirContrasena = new GridBagConstraints();
        gbcLblRepetirContrasena.insets = new Insets(8, 10, 8, 10);
        gbcLblRepetirContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcLblRepetirContrasena.gridx = 0;
        gbcLblRepetirContrasena.gridy = 6;

        JLabel lblRepetirContrasena = new JLabel("Repetir contraseña:");
        lblRepetirContrasena.setFont(UiFonts.BODY);
        add(lblRepetirContrasena, gbcLblRepetirContrasena);

        GridBagConstraints gbcTxtRepetirContrasena = new GridBagConstraints();
        gbcTxtRepetirContrasena.insets = new Insets(8, 10, 8, 10);
        gbcTxtRepetirContrasena.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtRepetirContrasena.gridx = 1;
        gbcTxtRepetirContrasena.gridy = 6;

        txtRepetirContrasena = new JPasswordField(20);
        add(txtRepetirContrasena, gbcTxtRepetirContrasena);

        // FECHA DE NACIMIENTO
        GridBagConstraints gbcLblFechaNacimiento = new GridBagConstraints();
        gbcLblFechaNacimiento.insets = new Insets(8, 10, 8, 10);
        gbcLblFechaNacimiento.fill = GridBagConstraints.HORIZONTAL;
        gbcLblFechaNacimiento.gridx = 0;
        gbcLblFechaNacimiento.gridy = 7;

        JLabel lblFechaNacimiento = new JLabel("Fecha de nacimiento:");
        lblFechaNacimiento.setFont(UiFonts.BODY);
        add(lblFechaNacimiento, gbcLblFechaNacimiento);

        GridBagConstraints gbcPckFechaNacimiento = new GridBagConstraints();
        gbcPckFechaNacimiento.insets = new Insets(8, 10, 8, 10);
        gbcPckFechaNacimiento.fill = GridBagConstraints.HORIZONTAL;
        gbcPckFechaNacimiento.gridx = 1;
        gbcPckFechaNacimiento.gridy = 7;

        DatePickerSettings settings = new DatePickerSettings();
        settings.setAllowEmptyDates(false);

        pckFechaNacimiento = new DatePicker(settings);

        settings.setDateRangeLimits(LocalDate.of(1900, 1, 1), LocalDate.now().minusYears(5));
        pckFechaNacimiento.setDate(LocalDate.of(2000, 1, 1));

        add(pckFechaNacimiento, gbcPckFechaNacimiento);

        // BOTON REGISTRAR
        GridBagConstraints gbcBtnRegistrar = new GridBagConstraints();
        gbcBtnRegistrar.insets = new Insets(8, 10, 8, 10);
        gbcBtnRegistrar.fill = GridBagConstraints.HORIZONTAL;
        gbcBtnRegistrar.gridx = 1;
        gbcBtnRegistrar.gridy = 8;

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(UiFonts.BUTTON);
        btnRegistrar.setPreferredSize(UiSizes.BUTTON_MEDIUM);
        add(btnRegistrar, gbcBtnRegistrar);
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public LocalDate getFechaNacimiento() {
        return pckFechaNacimiento.getDate();
    }

    public String getContrasena() {
        return new String(txtContrasena.getPassword());
    }

    public String getRepetirContrasena() {
        return new String(txtRepetirContrasena.getPassword());
    }

    public String getEmail() {
        return txtEmail.getText();
    }

    public String getApellidos() {
        return txtApellidos.getText();
    }

    public String getNombres() {
        return txtNombre.getText();
    }
}
