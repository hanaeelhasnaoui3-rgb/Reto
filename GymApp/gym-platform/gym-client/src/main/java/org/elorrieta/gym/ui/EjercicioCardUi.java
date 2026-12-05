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

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import org.elorrieta.gym.utils.CalculadoraEjercicio;
import org.elorrieta.gymcommon.modelo.Ejercicio;

public class EjercicioCardUi extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblNumero;
    private JLabel lblNombre;
    private JLabel lblTiempo;

    public EjercicioCardUi() {
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(10, 12, 10, 12));
        lblNumero = new JLabel("01");
        lblNumero.setFont(new Font("Arial", Font.BOLD, 18));
        lblNumero.setForeground(new Color(68, 188, 232));
        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0;
        a.gridy = 0;
        a.gridheight = 2;
        a.insets = new Insets(0, 0, 0, 14);
        add(lblNumero, a);
        lblNombre = new JLabel("Ejercicio");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
        lblNombre.setForeground(Color.WHITE);
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 1;
        b.gridy = 0;
        b.weightx = 1;
        b.anchor = GridBagConstraints.WEST;
        b.fill = GridBagConstraints.HORIZONTAL;
        add(lblNombre, b);
        lblTiempo = new JLabel("Tiempo: 0 s");
        lblTiempo.setForeground(new Color(164, 201, 224));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 1;
        c.gridy = 1;
        c.anchor = GridBagConstraints.WEST;
        add(lblTiempo, c);
    }

    public void mostrarEjercicio(Ejercicio ejercicio, int posicion) {
        if (ejercicio != null) {
            lblNumero.setText(String.format("%02d", posicion));
            lblNombre.setText(ejercicio.getNombre());
            lblTiempo.setText("Tiempo: " + CalculadoraEjercicio.formatearTiempo(ejercicio.getTiempo()) + " min");
        }
    }
}
