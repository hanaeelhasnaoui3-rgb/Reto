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
package org.elorrieta.gym.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.elorrieta.gym.utils.ProcesoUtils;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hilo que ejecuta un proceso independiente para guardar
 * una copia de seguridad de un usuario.
 * Envia los datos del usuario mediante argumentos.
 */
public class EjecutarBackupUsuario extends Thread {

    private static final Logger LOGGER = LoggerFactory.getLogger(EjecutarBackupUsuario.class.getName());

    private Usuario usuario;
    private String hash;

    /**
     * Crea el hilo con el usuario y su hash.
     *
     * @param usuario usuario que se quiere guardar
     * @param hash hash de la contrasena del usuario
     */
    public EjecutarBackupUsuario(Usuario usuario, String hash) {
        super();
        this.usuario = usuario;
        this.hash = hash;
    }

    /**
     * Inicia el proceso de backup y le envia los datos
     * del usuario. Lee los mensajes del proceso y espera
     * hasta que termine.
     */
    @Override
    public void run() {
        BufferedReader br = null;

        try {
            Process proceso = new ProcessBuilder(
                            ProcesoUtils.JAVA,
                            "-classpath",
                            ProcesoUtils.CLASSPATH,
                            "org.elorrieta.gym.backup.ProcesoBackupUsuario",
                            usuario.getEmail(),
                            hash,
                            usuario.getNombre(),
                            usuario.getApellidos(),
                            usuario.getFechaNacimiento(),
                            String.valueOf(usuario.getNivel()))
                    .redirectErrorStream(true)
                    .start();

            br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

            String linea;

            while ((linea = br.readLine()) != null) {
                LOGGER.info("Backup: {}", linea);
            }

            int codigo = proceso.waitFor();
            LOGGER.info("Backup process finished with code {}", codigo);

        } catch (IOException e) {
            LOGGER.error("Could not start the backup process", e);

        } catch (InterruptedException e) {
            LOGGER.error("Backup process interrupted", e);
            currentThread().interrupt();

        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e2) {
                LOGGER.error("Error closing the backup output", e2);
            }
        }
    }
}
