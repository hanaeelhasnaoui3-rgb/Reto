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
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Pantalla de perfil del usuario.
 */
public class PerfilUi extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextField txtEmail;
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private DatePicker pckFechaNacimiento;
    private JLabel lblNivel;
    private JPasswordField pwdNueva;
    private JPasswordField pwdRepetir;
    private JButton btnGuardar;
    private JButton btnVolver;

    private final Color fondo = new Color(5, 31, 56);
    private final Color panel = new Color(9, 43, 73);
    private final Color campo = new Color(12, 48, 78);
    private final Color borde = new Color(30, 79, 112);
    private final Color textoSecundario = new Color(164, 201, 224);

    public PerfilUi() {

        setLayout(new BorderLayout(0, 15));
        setBackground(fondo);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // CABECERA
        JPanel panelTitulo = new JPanel(new BorderLayout(0, 6));
        panelTitulo.setOpaque(false);

        JLabel titulo = new JLabel("Mi perfil");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(Color.WHITE);
        panelTitulo.add(titulo, BorderLayout.NORTH);

        JLabel subtitulo = new JLabel("Consulta y actualiza tus datos personales");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(textoSecundario);
        panelTitulo.add(subtitulo, BorderLayout.CENTER);

        add(panelTitulo, BorderLayout.NORTH);

        // FORMULARIO
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(panel);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde), new EmptyBorder(18, 24, 18, 24)));

        txtEmail = new JTextField();
        txtEmail.setEditable(false);
        estilizarCampo(txtEmail);
        txtEmail.setForeground(textoSecundario);

        txtNombre = new JTextField();
        estilizarCampo(txtNombre);

        txtApellidos = new JTextField();
        estilizarCampo(txtApellidos);

        DatePickerSettings settings = new DatePickerSettings();
        settings.setAllowEmptyDates(false);

        pckFechaNacimiento = new DatePicker(settings);

        settings.setDateRangeLimits(LocalDate.of(1900, 1, 1), LocalDate.now().minusYears(5));

        pckFechaNacimiento.setOpaque(false);
        estilizarCampo(pckFechaNacimiento.getComponentDateTextField());

        JButton btnCalendario = pckFechaNacimiento.getComponentToggleCalendarButton();
        btnCalendario.setBackground(borde);
        btnCalendario.setForeground(Color.WHITE);
        btnCalendario.setFocusPainted(false);

        lblNivel = new JLabel();
        lblNivel.setFont(new Font("Arial", Font.BOLD, 15));
        lblNivel.setForeground(new Color(68, 188, 232));

        pwdNueva = new JPasswordField();
        estilizarCampo(pwdNueva);

        pwdRepetir = new JPasswordField();
        estilizarCampo(pwdRepetir);

        agregarFila(panelFormulario, "Email:", txtEmail, 0);
        agregarFila(panelFormulario, "Nombre:", txtNombre, 1);
        agregarFila(panelFormulario, "Apellidos:", txtApellidos, 2);
        agregarFila(panelFormulario, "Fecha de nacimiento:", pckFechaNacimiento, 3);
        agregarFila(panelFormulario, "Nivel:", lblNivel, 4);
        agregarFila(panelFormulario, "Nueva contraseña:", pwdNueva, 5);
        agregarFila(panelFormulario, "Repetir contraseña:", pwdRepetir, 6);

        JLabel ayuda = new JLabel("Deja la contraseña vacía si no deseas cambiarla.");
        ayuda.setForeground(textoSecundario);
        ayuda.setFont(new Font("Arial", Font.PLAIN, 12));

        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 1;
        a.gridy = 7;
        a.anchor = GridBagConstraints.WEST;
        a.insets = new Insets(4, 0, 0, 0);
        panelFormulario.add(ayuda, a);

        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setOpaque(false);
        panelCentro.add(panelFormulario, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(panelCentro);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(fondo);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 15, 0));
        panelBotones.setOpaque(false);

        btnGuardar = new JButton("Guardar cambios");
        estilizarBoton(btnGuardar, new Color(40, 155, 85));
        panelBotones.add(btnGuardar);

        btnVolver = new JButton("Volver");
        estilizarBoton(btnVolver, new Color(15, 100, 154));
        panelBotones.add(btnVolver);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void estilizarCampo(JTextField componente) {

        componente.setFont(new Font("Arial", Font.PLAIN, 14));
        componente.setBackground(campo);
        componente.setForeground(Color.WHITE);
        componente.setCaretColor(Color.WHITE);
        componente.setPreferredSize(new Dimension(300, 36));
        componente.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde), new EmptyBorder(7, 10, 7, 10)));
    }

    private void estilizarBoton(JButton boton, Color color) {

        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(180, 42));
    }

    private void agregarFila(JPanel formulario, String texto, JComponent componente, int fila) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(textoSecundario);
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 14));

        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0;
        a.gridy = fila;
        a.anchor = GridBagConstraints.WEST;
        a.insets = new Insets(7, 0, 7, 24);
        formulario.add(etiqueta, a);

        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 1;
        b.gridy = fila;
        b.weightx = 1;
        b.fill = GridBagConstraints.HORIZONTAL;
        b.insets = new Insets(7, 0, 7, 0);
        formulario.add(componente, b);
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JButton getBtnVolver() {
        return btnVolver;
    }

    public String getNombre() {
        return txtNombre.getText().trim();
    }

    public String getApellidos() {
        return txtApellidos.getText().trim();
    }

    public LocalDate getFechaNacimiento() {
        return pckFechaNacimiento.getDate();
    }

    public String getNuevaContrasena() {
        return new String(pwdNueva.getPassword());
    }

    public String getRepetirContrasena() {
        return new String(pwdRepetir.getPassword());
    }

    public void mostrarDatos(String email, String nombre, String apellidos, LocalDate fechaNacimiento, int nivel) {

        txtEmail.setText(email);
        txtNombre.setText(nombre);
        txtApellidos.setText(apellidos);
        pckFechaNacimiento.setDate(fechaNacimiento);
        lblNivel.setText(String.valueOf(nivel));
    }

    public void limpiarContrasenas() {
        pwdNueva.setText("");
        pwdRepetir.setText("");
    }
}
