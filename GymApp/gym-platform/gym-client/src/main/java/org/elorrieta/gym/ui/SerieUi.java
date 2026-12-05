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
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import org.elorrieta.gymcommon.modelo.Serie;

public class SerieUi extends JPanel {

    private static final long serialVersionUID = 1L;

    private JLabel lblFoto;
    private JLabel lblNombre;
    private JLabel lblRepeticiones;
    private JLabel lblTiempo;
    private JLabel lblDescanso;

    private Border bordeNormal;

    public SerieUi(Serie serie) {

        bordeNormal = BorderFactory.createEtchedBorder();
        setBorder(bordeNormal);

        setPreferredSize(new Dimension(850, 135));
        setMinimumSize(new Dimension(500, 135));

        GridBagLayout layout = new GridBagLayout();
        layout.columnWidths = new int[] {200, 0, 125, 140, 0};
        layout.rowHeights = new int[] {35, 35, 0};
        layout.columnWeights = new double[] {0.0, 1.0, 0.0, 0.0, Double.MIN_VALUE};
        layout.rowWeights = new double[] {0.0, 0.0, Double.MIN_VALUE};
        setLayout(layout);

        // FOTO

        lblFoto = new JLabel("Sin imagen");
        lblFoto.setHorizontalAlignment(SwingConstants.CENTER);
        lblFoto.setPreferredSize(new Dimension(180, 110));

        GridBagConstraints gbcFoto = new GridBagConstraints();
        gbcFoto.gridx = 0;
        gbcFoto.gridy = 0;
        gbcFoto.gridheight = 2;
        gbcFoto.insets = new Insets(10, 10, 10, 10);
        add(lblFoto, gbcFoto);

        // NOMBRE

        lblNombre = new JLabel("Serie " + serie.getNumero());
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 16));

        GridBagConstraints gbcNombre = new GridBagConstraints();
        gbcNombre.gridx = 1;
        gbcNombre.gridy = 0;
        gbcNombre.anchor = GridBagConstraints.SOUTHWEST;
        gbcNombre.insets = new Insets(5, 10, 3, 5);
        add(lblNombre, gbcNombre);

        // REPETICIONES

        lblRepeticiones = new JLabel(serie.getRepeticiones() + " repeticiones");

        lblRepeticiones.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        GridBagConstraints gbcRepeticiones = new GridBagConstraints();
        gbcRepeticiones.gridx = 1;
        gbcRepeticiones.gridy = 1;
        gbcRepeticiones.anchor = GridBagConstraints.NORTHWEST;
        gbcRepeticiones.insets = new Insets(3, 10, 5, 5);
        add(lblRepeticiones, gbcRepeticiones);

        // TIEMPO

        lblTiempo = new JLabel("Serie: " + formatearTiempo(serie.getDuracionSegundos()));

        GridBagConstraints gbcTiempo = new GridBagConstraints();
        gbcTiempo.gridx = 2;
        gbcTiempo.gridy = 0;
        gbcTiempo.gridheight = 2;
        gbcTiempo.anchor = GridBagConstraints.CENTER;
        gbcTiempo.insets = new Insets(5, 10, 5, 10);
        add(lblTiempo, gbcTiempo);

        // DESCANSO

        lblDescanso = new JLabel("Descanso: " + formatearTiempo(serie.getDescansoSegundos()));

        GridBagConstraints gbcDescanso = new GridBagConstraints();
        gbcDescanso.gridx = 3;
        gbcDescanso.gridy = 0;
        gbcDescanso.gridheight = 2;
        gbcDescanso.anchor = GridBagConstraints.CENTER;
        gbcDescanso.insets = new Insets(5, 10, 5, 10);
        add(lblDescanso, gbcDescanso);
    }

    /**
     * Muestra una foto desde una URL.
     *
     * @param rutaImagen URL publica de la imagen
     */
    public void mostrarFoto(String rutaImagen) {

        lblFoto.setIcon(null);
        lblFoto.setText("Sin imagen");

        if (rutaImagen != null && !rutaImagen.isEmpty()) {

            URL url;
            try {
                url = new URL(rutaImagen);
                ImageIcon icono = new ImageIcon(url);

                if (icono.getIconWidth() > 0) {

                    Image imagen = icono.getImage().getScaledInstance(180, 110, Image.SCALE_SMOOTH);

                    lblFoto.setIcon(new ImageIcon(imagen));
                    lblFoto.setText("");
                }
            } catch (MalformedURLException e) {
                lblFoto.setText("Error de imagen");
            }
        }
    }

    private String formatearTiempo(int segundos) {

        int minutos = segundos / 60;
        int resto = segundos % 60;

        return String.format("%02d:%02d", minutos, resto);
    }

    public void actualizarTiempoSerie(int segundos) {
        lblTiempo.setText("Serie: " + formatearTiempo(segundos));
    }

    public void actualizarDescanso(int segundos) {
        lblDescanso.setText("Descanso: " + formatearTiempo(segundos));
    }

    public void destacar(boolean activa) {

        if (activa) {

            setBackground(UIManager.getColor("List.selectionBackground"));

            setBorder(BorderFactory.createLineBorder(UIManager.getColor("Component.focusColor"), 2));

        } else {

            setBackground(UIManager.getColor("Panel.background"));
            setBorder(bordeNormal);
        }

        repaint();
    }
}
