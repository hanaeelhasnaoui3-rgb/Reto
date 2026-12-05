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
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import org.elorrieta.gym.ui.renderers.EjercicioCardRenderer;
import org.elorrieta.gym.utils.VideoPlayer;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymcommon.modelo.Workout;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WorkoutUi extends JPanel {
    private static final Logger LOGGER = LoggerFactory.getLogger(WorkoutUi.class.getName());
    private static final long serialVersionUID = 1L;
    private JPanel PanelEjers;
    private JScrollPane scrollEjercicios;
    private JButton btnEmpezar;
    private JButton btnVerVideo;
    private JList<Ejercicio> listaEjercicios;
    private DefaultListModel<Ejercicio> modeloEjercicios;
    private JLabel lblNombreWorkout;
    private JLabel lblNivelWorkout;
    private JLabel lblEjercicios;
    private JTextArea txtDescripcion;
    private String videoUrl;
    private JPanel panelVideo;
    private VideoPlayer videoActual;
    private Color fondo = new Color(9, 43, 73);

    public WorkoutUi() {
        setLayout(new GridBagLayout());
        setBackground(fondo);
        setBorder(new LineBorder(new Color(30, 79, 112), 1, true));
        PanelEjers = new JPanel(new GridBagLayout());
        PanelEjers.setBackground(fondo);
        PanelEjers.setBorder(new EmptyBorder(20, 22, 20, 22));
        GridBagConstraints base = new GridBagConstraints();
        base.gridx = 0;
        base.gridy = 0;
        base.fill = GridBagConstraints.BOTH;
        base.weightx = 1;
        base.weighty = 1;
        add(PanelEjers, base);

        lblNombreWorkout = new JLabel("Selecciona un workout");
        lblNombreWorkout.setFont(new Font("Arial", Font.BOLD, 24));
        lblNombreWorkout.setForeground(Color.WHITE);
        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0;
        a.gridy = 0;
        a.weightx = 1;
        a.fill = GridBagConstraints.HORIZONTAL;
        a.insets = new Insets(0, 0, 10, 0);
        PanelEjers.add(lblNombreWorkout, a);

        lblNivelWorkout = new JLabel("Nivel -");
        lblNivelWorkout.setForeground(new Color(93, 206, 238));
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 0;
        b.gridy = 1;
        b.anchor = GridBagConstraints.WEST;
        b.insets = new Insets(0, 0, 15, 0);
        PanelEjers.add(lblNivelWorkout, b);

        txtDescripcion = new JTextArea("Selecciona un workout para ver sus detalles.");
        txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        txtDescripcion.setForeground(new Color(188, 214, 230));
        txtDescripcion.setBackground(fondo);
        txtDescripcion.setEditable(false);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setFocusable(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 0, 15, 0);
        PanelEjers.add(txtDescripcion, c);

        panelVideo = new JPanel(new BorderLayout());
        panelVideo.setPreferredSize(new Dimension(400, 200));
        panelVideo.setMinimumSize(new Dimension(200, 150));

        GridBagConstraints d = new GridBagConstraints();
        d.gridx = 0;
        d.gridy = 3;
        d.anchor = GridBagConstraints.WEST;
        d.insets = new Insets(0, 0, 20, 0);
        d.weightx = 1;
        d.weighty = 0;
        d.fill = GridBagConstraints.HORIZONTAL;
        PanelEjers.add(panelVideo, d);

        lblEjercicios = new JLabel("Ejercicios (0)");
        lblEjercicios.setFont(new Font("Arial", Font.BOLD, 18));
        lblEjercicios.setForeground(Color.WHITE);
        GridBagConstraints e = new GridBagConstraints();
        e.gridx = 0;
        e.gridy = 4;
        e.anchor = GridBagConstraints.WEST;
        e.insets = new Insets(0, 0, 10, 0);
        PanelEjers.add(lblEjercicios, e);

        modeloEjercicios = new DefaultListModel<Ejercicio>();
        listaEjercicios = new JList<Ejercicio>(modeloEjercicios);
        listaEjercicios.setCellRenderer(new EjercicioCardRenderer());
        listaEjercicios.setFixedCellHeight(75);
        listaEjercicios.setBackground(fondo);
        scrollEjercicios = new JScrollPane(listaEjercicios);
        scrollEjercicios.setBorder(null);
        GridBagConstraints f = new GridBagConstraints();
        f.gridx = 0;
        f.gridy = 5;
        f.weightx = 1;
        f.weighty = 1;
        f.fill = GridBagConstraints.BOTH;
        f.insets = new Insets(0, 0, 18, 0);
        PanelEjers.add(scrollEjercicios, f);

        btnEmpezar = new JButton("Empezar entrenamiento");
        btnEmpezar.setFont(new Font("Arial", Font.BOLD, 16));
        btnEmpezar.setForeground(Color.WHITE);
        btnEmpezar.setBackground(new Color(0, 144, 196));
        btnEmpezar.setFocusPainted(false);
        btnEmpezar.setEnabled(false);
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = 6;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.ipady = 15;
        PanelEjers.add(btnEmpezar, g);
    }

    public void mostrarWorkout(Workout workout) {

        if (workout != null) {

            lblNombreWorkout.setText(workout.getNombre());
            lblNivelWorkout.setText("Nivel " + workout.getNivel());

            txtDescripcion.setText(workout.getDescripcion() == null ? "" : workout.getDescripcion());

            setVideo(workout.getVideoUrl());

            mostrarEjercicios(workout.getEjercicios());

            btnEmpezar.setEnabled(
                    workout.getEjercicios() != null && !workout.getEjercicios().isEmpty());
        }
    }

    private void mostrarVideo(String videoUrl) {
        cerrarVideo();
        panelVideo.removeAll();
        if (videoUrl != null && !videoUrl.isEmpty()) {
            videoActual = new VideoPlayer(videoUrl);
            panelVideo.add(videoActual, BorderLayout.CENTER);
        }

        panelVideo.revalidate();
        panelVideo.repaint();
    }

    public void cerrarVideo() {
        if (videoActual != null) {
            videoActual.cerrar();
            videoActual = null;
        }
    }

    public void seleccionarEjercicio(int posicion) {
        if (posicion >= 0 && posicion < modeloEjercicios.size()) {
            listaEjercicios.setSelectedIndex(posicion);
            listaEjercicios.ensureIndexIsVisible(posicion);
        }
    }

    /**
     * Selects a saved exercise by its ID.
     *
     * @param ejercicioId the ID of the exercise to select
     */
    public void seleccionarEjercicioGuardado(int ejercicioId) {
        boolean encontrado = false;
        int i = 0;
        while (!encontrado && i < modeloEjercicios.size()) {
            Ejercicio ejercicio = modeloEjercicios.getElementAt(i);
            if (ejercicio != null && String.valueOf(ejercicioId).equals(String.valueOf(ejercicio.getId()))) {
                seleccionarEjercicio(i);
                encontrado = true;
            }
            i++;
        }

        if (!encontrado) {
            LOGGER.info("Ejercicio no encontrado: {}", ejercicioId);
        }
    }

    public void mostrarEjercicios(List<Ejercicio> ejercicios) {
        modeloEjercicios.clear();
        if (ejercicios != null) {
            for (Ejercicio ejercicio : ejercicios) modeloEjercicios.addElement(ejercicio);
        }
        lblEjercicios.setText("Ejercicios (" + modeloEjercicios.size() + ")");
    }

    public JButton getBtnEmpezar() {
        return btnEmpezar;
    }

    public void setBtnEmpezar(JButton btnEmpezar) {
        this.btnEmpezar = btnEmpezar;
    }

    public DefaultListModel<Ejercicio> getModeloEjercicios() {
        return modeloEjercicios;
    }

    public JButton getBtnVerVideo() {
        return btnVerVideo;
    }

    public void setVideo(String videoUrl) {
        this.videoUrl = videoUrl;
        mostrarVideo(videoUrl);
    }
}
