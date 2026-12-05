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
package org.elorrieta.gym.utils;

import java.awt.BorderLayout;
import java.io.File;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uk.co.caprica.vlcj.player.component.EmbeddedMediaPlayerComponent;

/**
 * Panel que permite reproducir videos utilizando VLC.
 * Se encarga de iniciar la reproduccion y liberar el reproductor.
 */
public class VideoPlayer extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER = LoggerFactory.getLogger(VideoPlayer.class);

    private final EmbeddedMediaPlayerComponent reproductor;
    private final String ruta;
    private boolean iniciado;
    private boolean cerrado;

    /**
     * Crea el panel de video y prepara el reproductor.
     *
     * @param ruta ruta del archivo de video
     */
    public VideoPlayer(String ruta) {
        this.ruta = ruta;
        setLayout(new BorderLayout());

        File archivo = new File(ruta);

        if (!archivo.isFile()) {
            LOGGER.warn("El archivo de vídeo no existe: {}", archivo.getAbsolutePath());
        }

        reproductor = new EmbeddedMediaPlayerComponent();
        add(reproductor, BorderLayout.CENTER);
    }

    /**
     * Inicia la reproduccion cuando el panel se añade a la interfaz.
     * Comprueba que el reproductor este disponible y no se haya iniciado.
     */
    @Override
    public void addNotify() {
        super.addNotify();

        SwingUtilities.invokeLater(() -> {
            if (!cerrado && !iniciado && reproductor.isDisplayable()) {
                boolean resultado = reproductor.mediaPlayer().media().play(ruta, ":input-repeat=65535");

                if (resultado) {
                    iniciado = true;
                    LOGGER.debug("Reproducción iniciada: {}", ruta);
                } else {
                    LOGGER.warn("No se pudo iniciar la reproducción: {}", ruta);
                }
            }
        });
    }

    /**
     * Cierra el reproductor y libera sus recursos.
     * Evita cerrarlo mas de una vez.
     */
    public void cerrar() {
        if (!cerrado) {
            cerrado = true;
            reproductor.release();
            LOGGER.debug("Reproductor VLC liberado.");
        }
    }
}
