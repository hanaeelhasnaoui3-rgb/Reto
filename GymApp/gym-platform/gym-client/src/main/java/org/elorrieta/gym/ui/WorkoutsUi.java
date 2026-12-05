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
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import org.elorrieta.gym.ui.renderers.WorkoutCardRenderer;
import org.elorrieta.gymcommon.modelo.Workout;

public class WorkoutsUi extends JPanel {
    private static final long serialVersionUID = 1L;
    private JButton btnRegresar;
    private JButton btnPerfilUsuario;
    private JList<Workout> listaWorkouts;
    private DefaultListModel<Workout> modelWorkouts;
    private JLabel lblTitulo;
    private WorkoutUi panel_ejercicios;
    private JComboBox<String> comboBox;
    private CabeceraUi cabecera;
    private JLabel lblNivel;
    private JPanel panelPrincipal;
    private JPanel panelFilter;
    private JPanel panelListaWorkouts;
    private JScrollPane scrollWorkouts;
    private boolean actualizandoNiveles = false;
    private List<Workout> todosWorkouts = new ArrayList<Workout>();
    private Color fondo = new Color(5, 31, 56);
    private Color panel = new Color(9, 43, 73);

    public WorkoutsUi() {
        GridBagLayout layout = new GridBagLayout();
        layout.columnWeights = new double[] {1.0};
        layout.rowWeights = new double[] {0.0, 0.0, 0.0, 1.0};
        setLayout(layout);
        setBackground(fondo);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        cabecera = new CabeceraUi();
        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0;
        a.gridy = 0;
        a.weightx = 1;
        a.fill = GridBagConstraints.HORIZONTAL;
        add(cabecera, a);

        lblTitulo = new JLabel("Workouts", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 0;
        b.gridy = 1;
        b.fill = GridBagConstraints.HORIZONTAL;
        b.insets = new Insets(15, 15, 15, 15);
        add(lblTitulo, b);

        panelFilter = new JPanel(new GridBagLayout());
        panelFilter.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 15, 12, 15);
        add(panelFilter, c);

        JPanel espacio = new JPanel();
        espacio.setOpaque(false);
        GridBagConstraints d = new GridBagConstraints();
        d.gridx = 0;
        d.gridy = 0;
        d.weightx = 1;
        d.fill = GridBagConstraints.HORIZONTAL;
        panelFilter.add(espacio, d);

        lblNivel = new JLabel("Filtrar por nivel:");
        lblNivel.setForeground(Color.WHITE);
        GridBagConstraints e = new GridBagConstraints();
        e.gridx = 1;
        e.gridy = 0;
        e.insets = new Insets(0, 0, 0, 10);
        panelFilter.add(lblNivel, e);

        comboBox = new JComboBox<String>();
        comboBox.addItem("Todos");
        comboBox.setBackground(panel);
        comboBox.setForeground(Color.WHITE);
        GridBagConstraints f = new GridBagConstraints();
        f.gridx = 2;
        f.gridy = 0;
        panelFilter.add(comboBox, f);

        GridBagLayout layoutPrincipal = new GridBagLayout();
        layoutPrincipal.columnWeights = new double[] {0.45, 0.55};
        layoutPrincipal.rowWeights = new double[] {1.0};
        layoutPrincipal.columnWidths = new int[] {350, 450};

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(layoutPrincipal);
        panelPrincipal.setBackground(fondo);

        panelPrincipal.setBorder(new EmptyBorder(0, 15, 15, 15));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = 3;
        g.weightx = 1;
        g.weighty = 1;
        g.fill = GridBagConstraints.BOTH;
        add(panelPrincipal, g);

        panelListaWorkouts = new JPanel(new GridBagLayout());
        panelListaWorkouts.setBackground(panel);
        panelListaWorkouts.setBorder(new LineBorder(new Color(30, 79, 112), 1, true));
        GridBagConstraints h = new GridBagConstraints();
        h.gridx = 0;
        h.gridy = 0;
        h.weightx = 0.45;
        h.weighty = 1;
        h.fill = GridBagConstraints.BOTH;
        h.insets = new Insets(0, 0, 0, 10);
        panelPrincipal.add(panelListaWorkouts, h);

        modelWorkouts = new DefaultListModel<Workout>();
        listaWorkouts = new JList<Workout>(modelWorkouts);
        listaWorkouts.setCellRenderer(new WorkoutCardRenderer());
        listaWorkouts.setFixedCellHeight(85);
        listaWorkouts.setBackground(panel);
        listaWorkouts.setSelectionBackground(new Color(15, 100, 154));
        listaWorkouts.setBorder(new EmptyBorder(8, 8, 8, 8));
        scrollWorkouts = new JScrollPane(listaWorkouts);
        scrollWorkouts.setBorder(null);

        GridBagConstraints i = new GridBagConstraints();
        i.gridx = 0;
        i.gridy = 0;
        i.weightx = 1;
        i.weighty = 1;
        i.fill = GridBagConstraints.BOTH;
        i.insets = new Insets(10, 10, 10, 10);
        panelListaWorkouts.add(scrollWorkouts, i);

        panel_ejercicios = new WorkoutUi();
        GridBagConstraints j = new GridBagConstraints();
        j.gridx = 1;
        j.gridy = 0;
        j.weightx = 0.55;
        j.weighty = 1;
        j.fill = GridBagConstraints.BOTH;
        panelPrincipal.add(panel_ejercicios, j);
    }

    public void mostrarWorkouts(List<Workout> workouts) {

        todosWorkouts.clear();

        if (workouts != null) {
            todosWorkouts.addAll(workouts);
        }

        actualizarNiveles();
        filtrarWorkouts();
    }

    private void actualizarNiveles() {

        actualizandoNiveles = true;

        comboBox.removeAllItems();
        comboBox.addItem("Todos");

        for (int nivel = 0; nivel <= 2; nivel++) {

            boolean encontrado = false;

            for (Workout workout : todosWorkouts) {

                if (workout != null && workout.getNivel() == nivel) {
                    encontrado = true;
                }
            }

            if (encontrado) {
                comboBox.addItem(nombreNivel(nivel));
            }
        }

        comboBox.setSelectedIndex(0);

        actualizandoNiveles = false;
    }

    public void filtrarWorkouts() {

        if (!actualizandoNiveles) {

            String nivelSeleccionado = (String) comboBox.getSelectedItem();

            modelWorkouts.clear();

            for (Workout workout : todosWorkouts) {

                if (workout != null
                        && ("Todos".equals(nivelSeleccionado)
                                || nombreNivel(workout.getNivel()).equals(nivelSeleccionado))) {

                    modelWorkouts.addElement(workout);
                }
            }
        }
    }

    private String nombreNivel(int nivel) {

        String nombre = "Desconocido";

        switch (nivel) {
            case 0:
                nombre = "Beginner";
                break;
            case 1:
                nombre = "Intermediate";
                break;
            case 2:
                nombre = "Advanced";
                break;
            default:
                break;
        }

        return nombre;
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public void setBtnRegresar(JButton btnRegresar) {
        this.btnRegresar = btnRegresar;
    }

    public JButton getBtnPerfilUsuario() {
        return btnPerfilUsuario;
    }

    public void setBtnPerfilUsuario(JButton btnPerfilUsuario) {
        this.btnPerfilUsuario = btnPerfilUsuario;
    }

    public JList<Workout> getListaWorkouts() {
        return listaWorkouts;
    }

    public void setListaWorkouts(JList<Workout> listaWorkouts) {
        this.listaWorkouts = listaWorkouts;
    }

    public DefaultListModel<Workout> getModelWorkouts() {
        return modelWorkouts;
    }

    public void setModelWorkouts(DefaultListModel<Workout> modelWorkouts) {
        this.modelWorkouts = modelWorkouts;
    }

    public WorkoutUi getPanel_ejercicios() {
        return panel_ejercicios;
    }

    public void setPanel_ejercicios(WorkoutUi panel_ejercicios) {
        this.panel_ejercicios = panel_ejercicios;
    }

    public JComboBox<String> getComboBox() {
        return comboBox;
    }

    public void setComboBox(JComboBox<String> comboBox) {
        this.comboBox = comboBox;
    }

    public CabeceraUi getCabecera() {
        return cabecera;
    }
}
