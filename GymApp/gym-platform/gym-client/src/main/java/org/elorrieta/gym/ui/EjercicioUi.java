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

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import org.elorrieta.gymcommon.modelo.Serie;

public class EjercicioUi extends JPanel {

    private static final long serialVersionUID = 1L;

    private JLabel lblNombreEjercicio;
    private JLabel lblWorkout;
    private JLabel lblDescripcion;
    private JLabel lblTiempoEjercicio;
    private JLabel lblTiempoWorkout;
    private JLabel lblFotoEjercicio;
    private CabeceraUi cabecera;

    private JPanel panelListaSeries;
    private ArrayList<SerieUi> panelesSeries = new ArrayList<>();

    private JButton btnSalir;
    private JButton btnIniciar;

    public EjercicioUi() {

        setBorder(new EmptyBorder(12, 15, 12, 15));

        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] {0, 0};
        gridBagLayout.rowHeights = new int[] {0, 0, 0, 0, 0, 0};
        gridBagLayout.columnWeights = new double[] {1.0, Double.MIN_VALUE};
        gridBagLayout.rowWeights = new double[] {0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
        setLayout(gridBagLayout);

        cabecera = new CabeceraUi();

        GridBagConstraints gbc_cabecera = new GridBagConstraints();
        gbc_cabecera.gridx = 0;
        gbc_cabecera.gridy = 0;
        gbc_cabecera.weightx = 1.0;
        gbc_cabecera.fill = GridBagConstraints.HORIZONTAL;
        gbc_cabecera.insets = new Insets(0, 0, 10, 0);

        add(cabecera, gbc_cabecera);

        // =========================================
        // 1. CABECERA
        // =========================================

        JPanel panelCabecera = new JPanel();

        GridBagConstraints gbc_panelCabecera = new GridBagConstraints();
        gbc_panelCabecera.insets = new Insets(0, 0, 12, 0);
        gbc_panelCabecera.fill = GridBagConstraints.HORIZONTAL;
        gbc_panelCabecera.weightx = 1.0;
        gbc_panelCabecera.gridx = 0;
        gbc_panelCabecera.gridy = 1;
        add(panelCabecera, gbc_panelCabecera);

        GridBagLayout gbl_panelCabecera = new GridBagLayout();
        gbl_panelCabecera.columnWidths = new int[] {0, 0, 0};
        gbl_panelCabecera.rowHeights = new int[] {0, 0, 0};
        gbl_panelCabecera.columnWeights = new double[] {1.0, 0.0, Double.MIN_VALUE};
        gbl_panelCabecera.rowWeights = new double[] {0.0, 0.0, Double.MIN_VALUE};

        panelCabecera.setLayout(gbl_panelCabecera);

        // TÍTULO PRINCIPAL

        JLabel lblTitulo = new JLabel("GYM APP");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));

        GridBagConstraints gbc_lblTitulo = new GridBagConstraints();
        gbc_lblTitulo.anchor = GridBagConstraints.WEST;
        gbc_lblTitulo.insets = new Insets(3, 5, 3, 5);
        gbc_lblTitulo.gridx = 0;
        gbc_lblTitulo.gridy = 0;

        panelCabecera.add(lblTitulo, gbc_lblTitulo);

        // SUBTÍTULO

        JLabel lblSubtitulo = new JLabel("Realiza tu entrenamiento paso a paso");

        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        GridBagConstraints gbc_lblSubtitulo = new GridBagConstraints();
        gbc_lblSubtitulo.anchor = GridBagConstraints.WEST;
        gbc_lblSubtitulo.insets = new Insets(0, 5, 5, 5);
        gbc_lblSubtitulo.gridx = 0;
        gbc_lblSubtitulo.gridy = 1;

        panelCabecera.add(lblSubtitulo, gbc_lblSubtitulo);

        // CRONÓMETRO GENERAL DEL WORKOUT

        JPanel panelTiempoWorkout = new JPanel(new GridBagLayout());

        JLabel lblTituloWorkout = new JLabel("Tiempo total del workout");

        lblTituloWorkout.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        GridBagConstraints gbcTituloWorkout = new GridBagConstraints();
        gbcTituloWorkout.gridx = 0;
        gbcTituloWorkout.gridy = 0;
        gbcTituloWorkout.insets = new Insets(0, 0, 5, 0);

        panelTiempoWorkout.add(lblTituloWorkout, gbcTituloWorkout);

        lblTiempoWorkout = new JLabel("00:00");
        lblTiempoWorkout.setFont(new Font("Segoe UI", Font.BOLD, 28));

        lblTiempoWorkout.setHorizontalAlignment(SwingConstants.CENTER);

        GridBagConstraints gbcTiempoWorkout = new GridBagConstraints();
        gbcTiempoWorkout.gridx = 0;
        gbcTiempoWorkout.gridy = 1;

        panelTiempoWorkout.add(lblTiempoWorkout, gbcTiempoWorkout);

        // COLOCAR CRONÓMETRO A LA DERECHA

        GridBagConstraints gbc_panelTiempoWorkout = new GridBagConstraints();

        gbc_panelTiempoWorkout.gridx = 1;
        gbc_panelTiempoWorkout.gridy = 0;
        gbc_panelTiempoWorkout.gridheight = 2;
        gbc_panelTiempoWorkout.anchor = GridBagConstraints.NORTHEAST;
        gbc_panelTiempoWorkout.insets = new Insets(5, 5, 5, 5);

        panelCabecera.add(panelTiempoWorkout, gbc_panelTiempoWorkout);

        // =========================================
        // 2. PANEL SUPERIOR
        // =========================================

        JPanel panelSuperior = new JPanel();

        GridBagConstraints gbc_panelSuperior = new GridBagConstraints();
        gbc_panelSuperior.insets = new Insets(0, 0, 12, 0);
        gbc_panelSuperior.fill = GridBagConstraints.HORIZONTAL;
        gbc_panelSuperior.gridx = 0;
        gbc_panelSuperior.gridy = 2;
        add(panelSuperior, gbc_panelSuperior);

        GridBagLayout gbl_panelSuperior = new GridBagLayout();
        gbl_panelSuperior.columnWidths = new int[] {0, 0, 0};
        gbl_panelSuperior.rowHeights = new int[] {0, 0};
        gbl_panelSuperior.columnWeights = new double[] {1.0, 0.7, Double.MIN_VALUE};
        gbl_panelSuperior.rowWeights = new double[] {1.0, Double.MIN_VALUE};
        panelSuperior.setLayout(gbl_panelSuperior);

        // INFORMACION DEL EJERCICIO

        JPanel panelInformacion = new JPanel();

        GridBagConstraints gbc_panelInformacion = new GridBagConstraints();
        gbc_panelInformacion.insets = new Insets(0, 0, 0, 8);
        gbc_panelInformacion.fill = GridBagConstraints.BOTH;
        gbc_panelInformacion.gridx = 0;
        gbc_panelInformacion.gridy = 0;
        panelSuperior.add(panelInformacion, gbc_panelInformacion);

        GridBagLayout gbl_panelInformacion = new GridBagLayout();
        gbl_panelInformacion.columnWidths = new int[] {280, 0, 0};
        gbl_panelInformacion.rowHeights = new int[] {0, 0, 0, 0};
        gbl_panelInformacion.columnWeights = new double[] {0.0, 1.0, Double.MIN_VALUE};
        gbl_panelInformacion.rowWeights = new double[] {0.0, 0.0, 1.0, Double.MIN_VALUE};
        panelInformacion.setLayout(gbl_panelInformacion);

        lblFotoEjercicio = new JLabel("[Foto]");
        lblFotoEjercicio.setHorizontalAlignment(SwingConstants.CENTER);
        lblFotoEjercicio.setPreferredSize(new Dimension(260, 170));

        GridBagConstraints gbc_lblFotoEjercicio = new GridBagConstraints();
        gbc_lblFotoEjercicio.gridheight = 3;
        gbc_lblFotoEjercicio.insets = new Insets(10, 10, 10, 10);
        gbc_lblFotoEjercicio.gridx = 0;
        gbc_lblFotoEjercicio.gridy = 0;
        panelInformacion.add(lblFotoEjercicio, gbc_lblFotoEjercicio);

        lblNombreEjercicio = new JLabel("Nombre del ejercicio");
        lblNombreEjercicio.setFont(new Font("Segoe UI", Font.BOLD, 18));

        GridBagConstraints gbc_lblNombreEjercicio = new GridBagConstraints();
        gbc_lblNombreEjercicio.anchor = GridBagConstraints.WEST;
        gbc_lblNombreEjercicio.insets = new Insets(10, 5, 3, 10);
        gbc_lblNombreEjercicio.gridx = 1;
        gbc_lblNombreEjercicio.gridy = 0;
        panelInformacion.add(lblNombreEjercicio, gbc_lblNombreEjercicio);

        lblWorkout = new JLabel("Workout");
        lblWorkout.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        GridBagConstraints gbc_lblWorkout = new GridBagConstraints();
        gbc_lblWorkout.anchor = GridBagConstraints.WEST;
        gbc_lblWorkout.insets = new Insets(2, 5, 3, 10);
        gbc_lblWorkout.gridx = 1;
        gbc_lblWorkout.gridy = 1;
        panelInformacion.add(lblWorkout, gbc_lblWorkout);

        lblDescripcion = new JLabel("Descripción del ejercicio");
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
        gbc_lblDescripcion.gridx = 1;
        gbc_lblDescripcion.gridy = 2;
        gbc_lblDescripcion.weightx = 1.0;
        gbc_lblDescripcion.fill = GridBagConstraints.HORIZONTAL;
        gbc_lblDescripcion.anchor = GridBagConstraints.NORTHWEST;
        gbc_lblDescripcion.insets = new Insets(5, 15, 5, 10);
        panelInformacion.add(lblDescripcion, gbc_lblDescripcion);

        // =========================================
        // CRONÓMETRO DEL EJERCICIO
        // =========================================

        JPanel panelCronometro = new JPanel();

        GridBagConstraints gbc_panelCronometro = new GridBagConstraints();

        gbc_panelCronometro.fill = GridBagConstraints.BOTH;
        gbc_panelCronometro.gridx = 1;
        gbc_panelCronometro.gridy = 0;

        panelSuperior.add(panelCronometro, gbc_panelCronometro);

        GridBagLayout gbl_panelCronometro = new GridBagLayout();

        gbl_panelCronometro.columnWidths = new int[] {0, 0};
        gbl_panelCronometro.rowHeights = new int[] {0, 0, 0};

        gbl_panelCronometro.columnWeights = new double[] {1.0, Double.MIN_VALUE};

        gbl_panelCronometro.rowWeights = new double[] {0.0, 1.0, Double.MIN_VALUE};

        panelCronometro.setLayout(gbl_panelCronometro);

        // TÍTULO DEL CRONÓMETRO

        JLabel lblTituloTiempo = new JLabel("Tiempo del ejercicio");

        lblTituloTiempo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        GridBagConstraints gbc_lblTituloTiempo = new GridBagConstraints();

        gbc_lblTituloTiempo.insets = new Insets(12, 10, 5, 10);
        gbc_lblTituloTiempo.gridx = 0;
        gbc_lblTituloTiempo.gridy = 0;

        panelCronometro.add(lblTituloTiempo, gbc_lblTituloTiempo);

        // TIEMPO DEL EJERCICIO

        lblTiempoEjercicio = new JLabel("00:00");

        lblTiempoEjercicio.setFont(new Font("Segoe UI", Font.BOLD, 28));

        lblTiempoEjercicio.setHorizontalAlignment(SwingConstants.CENTER);

        GridBagConstraints gbc_lblTiempoEjercicio = new GridBagConstraints();

        gbc_lblTiempoEjercicio.insets = new Insets(5, 15, 12, 15);

        gbc_lblTiempoEjercicio.gridx = 0;
        gbc_lblTiempoEjercicio.gridy = 1;

        panelCronometro.add(lblTiempoEjercicio, gbc_lblTiempoEjercicio);

        // =========================================
        // 3. LISTA DE SERIES
        // =========================================

        JScrollPane scrollSeries = new JScrollPane();
        scrollSeries.setPreferredSize(new Dimension(600, 350));
        scrollSeries.setMinimumSize(new Dimension(400, 250));
        GridBagConstraints gbc_scrollSeries = new GridBagConstraints();
        gbc_scrollSeries.insets = new Insets(0, 0, 12, 0);
        gbc_scrollSeries.fill = GridBagConstraints.BOTH;
        gbc_scrollSeries.gridx = 0;
        gbc_scrollSeries.gridy = 3;
        gbc_scrollSeries.weightx = 1.0;
        gbc_scrollSeries.weighty = 1.0;

        add(scrollSeries, gbc_scrollSeries);

        scrollSeries.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollSeries.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollSeries.getVerticalScrollBar().setUnitIncrement(16);

        panelListaSeries = new JPanel();
        scrollSeries.setViewportView(panelListaSeries);

        GridBagLayout gbl_panelListaSeries = new GridBagLayout();
        gbl_panelListaSeries.columnWidths = new int[] {0, 0};
        gbl_panelListaSeries.rowHeights = new int[] {0, 0};
        gbl_panelListaSeries.columnWeights = new double[] {1.0, Double.MIN_VALUE};
        gbl_panelListaSeries.rowWeights = new double[] {0.0, Double.MIN_VALUE};
        panelListaSeries.setLayout(gbl_panelListaSeries);

        // =========================================
        // 4. BOTONES
        // =========================================

        JPanel panelBotones = new JPanel();

        GridBagConstraints gbc_panelBotones = new GridBagConstraints();
        gbc_panelBotones.fill = GridBagConstraints.HORIZONTAL;
        gbc_panelBotones.gridx = 0;
        gbc_panelBotones.gridy = 4;
        add(panelBotones, gbc_panelBotones);

        GridBagLayout gbl_panelBotones = new GridBagLayout();
        gbl_panelBotones.columnWidths = new int[] {0, 0, 0};
        gbl_panelBotones.rowHeights = new int[] {0, 0};
        gbl_panelBotones.columnWeights = new double[] {1.0, 1.0, Double.MIN_VALUE};
        gbl_panelBotones.rowWeights = new double[] {0.0, Double.MIN_VALUE};
        panelBotones.setLayout(gbl_panelBotones);

        btnIniciar = new JButton("Iniciar");

        GridBagConstraints gbc_btnIniciar = new GridBagConstraints();
        gbc_btnIniciar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnIniciar.insets = new Insets(0, 0, 0, 5);
        gbc_btnIniciar.gridx = 0;
        gbc_btnIniciar.gridy = 0;
        panelBotones.add(btnIniciar, gbc_btnIniciar);

        btnSalir = new JButton("Salir");

        GridBagConstraints gbc_btnSalir = new GridBagConstraints();
        gbc_btnSalir.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnSalir.insets = new Insets(0, 5, 0, 0);
        gbc_btnSalir.gridx = 1;
        gbc_btnSalir.gridy = 0;
        panelBotones.add(btnSalir, gbc_btnSalir);
    }

    // =========================================
    // 5. MOSTRAR SERIES DINAMICAMENTE
    // =========================================

    public void mostrarSeries(List<Serie> series) {

        panelListaSeries.removeAll();
        panelesSeries.clear();

        JLabel lblTituloSeries = new JLabel("Series del ejercicio");
        lblTituloSeries.setFont(new Font("Segoe UI", Font.BOLD, 18));

        GridBagConstraints gbc_lblTituloSeries = new GridBagConstraints();
        gbc_lblTituloSeries.anchor = GridBagConstraints.WEST;
        gbc_lblTituloSeries.insets = new Insets(12, 12, 10, 12);
        gbc_lblTituloSeries.gridx = 0;
        gbc_lblTituloSeries.gridy = 0;
        panelListaSeries.add(lblTituloSeries, gbc_lblTituloSeries);

        for (int i = 0; i < series.size(); i++) {

            Serie serie = series.get(i);
            System.out.println("Serie " + serie.getNumero());
            System.out.println("Imagen: " + serie.getImagen());

            System.out.println("Numero: " + serie.getNumero());
            SerieUi panelSerie = new SerieUi(serie);
            panelSerie.mostrarFoto(serie.getImagen());

            GridBagConstraints gbc_panelSerie = new GridBagConstraints();
            gbc_panelSerie.fill = GridBagConstraints.HORIZONTAL;
            gbc_panelSerie.weightx = 1.0;
            gbc_panelSerie.insets = new Insets(5, 12, 5, 12);
            gbc_panelSerie.gridx = 0;
            gbc_panelSerie.gridy = i + 1;
            panelListaSeries.add(panelSerie, gbc_panelSerie);

            panelesSeries.add(panelSerie);
        }

        JPanel panelEspacio = new JPanel();

        GridBagConstraints gbc_panelEspacio = new GridBagConstraints();
        gbc_panelEspacio.weighty = 1.0;
        gbc_panelEspacio.gridx = 0;
        gbc_panelEspacio.gridy = series.size() + 1;
        panelListaSeries.add(panelEspacio, gbc_panelEspacio);

        panelListaSeries.revalidate();
        panelListaSeries.repaint();
    }

    // =========================================
    // 6. OBTENER PANEL DE UNA SERIE
    // =========================================

    public SerieUi getPanelSerie(int posicion) {

        SerieUi panel = null;

        if (posicion >= 0 && posicion < panelesSeries.size()) {
            panel = panelesSeries.get(posicion);
        }

        return panel;
    }

    /**
     * Muestra la imagen de un ejercicio desde una URL.
     *
     * @param rutaImagen URL de la imagen
     */
    public void mostrarFotoEjercicio(String rutaImagen) {

        lblFotoEjercicio.setIcon(null);
        lblFotoEjercicio.setText("Sin imagen");

        if (rutaImagen != null && !rutaImagen.isEmpty()) {
            URL url;
            try {
                url = new URL(rutaImagen);
                ImageIcon icono = new ImageIcon(url);

                if (icono.getIconWidth() > 0) {

                    Image imagen = icono.getImage().getScaledInstance(260, 170, Image.SCALE_SMOOTH);

                    lblFotoEjercicio.setIcon(new ImageIcon(imagen));
                    lblFotoEjercicio.setText("");
                }
            } catch (MalformedURLException e) {
                lblFotoEjercicio.setText("Error de imagen");
            }
        }
    }

    public JLabel getLblNombreEjercicio() {
        return lblNombreEjercicio;
    }

    public JLabel getLblWorkout() {
        return lblWorkout;
    }

    public JLabel getLblDescripcion() {
        return lblDescripcion;
    }

    public JLabel getLblTiempoEjercicio() {
        return lblTiempoEjercicio;
    }

    public JLabel getLblTiempoWorkout() {
        return lblTiempoWorkout;
    }

    public JLabel getLblFotoEjercicio() {
        return lblFotoEjercicio;
    }

    public JPanel getPanelListaSeries() {
        return panelListaSeries;
    }

    public JButton getBtnSalir() {
        return btnSalir;
    }

    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    public CabeceraUi getCabecera() {
        return cabecera;
    }
}
