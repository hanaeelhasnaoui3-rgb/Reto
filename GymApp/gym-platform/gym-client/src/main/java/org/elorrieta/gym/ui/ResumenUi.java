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
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

/**
 * Pantalla de resumen final del workout.
 */
public class ResumenUi extends JPanel {
    private static final long serialVersionUID = 1L;

    private JLabel lblEjerciciosRealizados;
    private JLabel lblTiempoTotal;
    private JLabel lblPorcentaje;
    private JLabel lblMensaje;

    private JProgressBar barraProgreso;
    private JButton btnAceptar;

    /**
     * Crea la pantalla de resumen.
     */
    public ResumenUi() {

        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(35, 65, 35, 65));

        // CABECERA
        JPanel cabecera = new JPanel();
        cabecera.setLayout(new BoxLayout(cabecera, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Resumen del entrenamiento");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 29f));
        titulo.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Estos son los resultados de tu workout");
        subtitulo.setAlignmentX(CENTER_ALIGNMENT);

        cabecera.add(titulo);
        cabecera.add(Box.createVerticalStrut(12));
        cabecera.add(subtitulo);

        add(cabecera, BorderLayout.NORTH);

        // CONTENIDO CENTRAL

        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        JPanel panelDatos = new JPanel(new GridLayout(1, 3, 18, 0));
        panelDatos.setMaximumSize(new Dimension(900, 145));

        lblEjerciciosRealizados = new JLabel("0 de 0");
        lblTiempoTotal = new JLabel("00:00");
        lblPorcentaje = new JLabel("0 %");

        panelDatos.add(crearTarjeta("Ejercicios realizados", lblEjerciciosRealizados));

        panelDatos.add(crearTarjeta("Tiempo total", lblTiempoTotal));

        panelDatos.add(crearTarjeta("Completado", lblPorcentaje));

        contenido.add(Box.createVerticalStrut(25));
        contenido.add(panelDatos);
        contenido.add(Box.createVerticalStrut(35));

        // BARRA DE PROGRESO

        JPanel panelProgreso = new JPanel(new BorderLayout(0, 12));
        panelProgreso.setMaximumSize(new Dimension(900, 65));

        JLabel tituloProgreso = new JLabel("Progreso del workout");
        tituloProgreso.setFont(tituloProgreso.getFont().deriveFont(Font.BOLD, 16f));

        barraProgreso = new JProgressBar(0, 100);
        barraProgreso.setValue(0);
        barraProgreso.setStringPainted(true);
        barraProgreso.setString("0 %");
        barraProgreso.setPreferredSize(new Dimension(600, 20));

        panelProgreso.add(tituloProgreso, BorderLayout.NORTH);
        panelProgreso.add(barraProgreso, BorderLayout.CENTER);

        contenido.add(panelProgreso);
        contenido.add(Box.createVerticalStrut(35));

        // MENSAJE MOTIVACIONAL

        JPanel panelMensaje = new JPanel(new BorderLayout());
        panelMensaje.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(), BorderFactory.createEmptyBorder(25, 20, 25, 20)));

        panelMensaje.setMaximumSize(new Dimension(900, 110));

        lblMensaje = new JLabel("Sigue entrenando");
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setFont(lblMensaje.getFont().deriveFont(Font.BOLD, 19f));

        panelMensaje.add(lblMensaje, BorderLayout.CENTER);
        contenido.add(panelMensaje);

        add(contenido, BorderLayout.CENTER);

        // BOTON INFERIOR

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));

        btnAceptar = new JButton("Volver a workouts");
        btnAceptar.setPreferredSize(new Dimension(240, 45));
        btnAceptar.setFont(btnAceptar.getFont().deriveFont(Font.BOLD, 15f));

        panelBotones.add(btnAceptar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    /**
     * Crea una tarjeta de resultado.
     *
     * @param titulo nombre del resultado
     * @param valor  etiqueta del valor
     * @return panel de resultado
     */
    private JPanel crearTarjeta(String titulo, JLabel valor) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(), BorderFactory.createEmptyBorder(22, 12, 22, 12)));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        valor.setFont(valor.getFont().deriveFont(Font.BOLD, 27f));
        valor.setAlignmentX(CENTER_ALIGNMENT);
        valor.setHorizontalAlignment(SwingConstants.CENTER);

        tarjeta.add(Box.createVerticalGlue());
        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalStrut(18));
        tarjeta.add(valor);
        tarjeta.add(Box.createVerticalGlue());

        return tarjeta;
    }

    /**
     * Devuelve el boton de confirmacion.
     *
     * @return boton de confirmacion
     */
    public JButton getBtnAceptar() {
        return btnAceptar;
    }

    /**
     * Muestra los resultados del workout.
     *
     * @param realizados  ejercicios terminados
     * @param total       total de ejercicios
     * @param tiempoTotal tiempo total del workout
     * @param porcentaje  porcentaje completado
     * @param mensaje     mensaje motivacional
     */
    public void mostrarResumen(int realizados, int total, String tiempoTotal, int porcentaje, String mensaje) {
        lblEjerciciosRealizados.setText(realizados + " de " + total);
        lblTiempoTotal.setText(tiempoTotal);
        lblPorcentaje.setText(porcentaje + " %");
        lblMensaje.setText(mensaje);

        barraProgreso.setValue(porcentaje);
        barraProgreso.setString(porcentaje + " %");
    }
}
