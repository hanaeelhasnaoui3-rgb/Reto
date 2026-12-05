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
import org.elorrieta.gymcommon.modelo.Workout;

public class WorkoutCardUi extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblIcono;
    private JLabel lblNombre;
    private JLabel lblNivel;
    private JLabel lblNumeroEjercicios;

    public WorkoutCardUi() {

        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(12, 14, 12, 14));

        lblIcono = new JLabel("\u25cf");
        lblIcono.setFont(new Font("Arial", Font.BOLD, 26));
        lblIcono.setForeground(new Color(68, 188, 232));

        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0;
        a.gridy = 0;
        a.gridheight = 2;
        a.insets = new Insets(0, 0, 0, 15);
        add(lblIcono, a);

        lblNombre = new JLabel("Nombre workout");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 15));
        lblNombre.setForeground(Color.WHITE);
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 1;
        b.gridy = 0;
        b.weightx = 1;
        b.anchor = GridBagConstraints.WEST;
        b.fill = GridBagConstraints.HORIZONTAL;
        add(lblNombre, b);

        JPanel panelDatos = new JPanel(new GridBagLayout());
        panelDatos.setOpaque(false);
        lblNivel = new JLabel("Nivel 0");
        lblNivel.setForeground(new Color(164, 201, 224));
        lblNumeroEjercicios = new JLabel("0 ejercicios");
        lblNumeroEjercicios.setForeground(new Color(164, 201, 224));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(0, 0, 0, 15);
        panelDatos.add(lblNivel, c);

        GridBagConstraints cd = new GridBagConstraints();

        cd.gridx = 1;
        cd.insets = new Insets(0, 0, 0, 0);
        panelDatos.add(lblNumeroEjercicios, cd);
        GridBagConstraints d = new GridBagConstraints();
        d.gridx = 1;
        d.gridy = 1;
        d.anchor = GridBagConstraints.WEST;
        add(panelDatos, d);
    }

    public void mostrarWorkout(Workout workout) {

        if (workout != null) {

            lblNombre.setText(workout.getNombre());

            switch (workout.getNivel()) {
                case 0:
                    lblNivel.setText("Beginner");
                    break;

                case 1:
                    lblNivel.setText("Intermediate");
                    break;

                case 2:
                    lblNivel.setText("Advanced");
                    break;

                default:
                    lblNivel.setText("Desconocido");
                    break;
            }

            lblNumeroEjercicios.setText(workout.getNumeroEjercicios() + " ejercicios");
        }
    }
}
