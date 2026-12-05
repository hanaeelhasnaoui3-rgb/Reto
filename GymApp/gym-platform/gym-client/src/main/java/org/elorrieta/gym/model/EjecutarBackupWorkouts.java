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
import java.io.ObjectOutputStream;
import org.elorrieta.gym.utils.ProcesoUtils;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hilo que ejecuta un proceso independiente para guardar
 * una copia de seguridad de los workouts.
 * Envia los workouts al proceso mediante ObjectOutputStream.
 */
public class EjecutarBackupWorkouts extends Thread {

    private static final Logger LOGGER = LoggerFactory.getLogger(EjecutarBackupWorkouts.class.getName());

    private final Workouts workouts;

    /**
     * Crea el hilo con los workouts que se quieren guardar.
     *
     * @param workouts workouts que se van a guardar
     */
    public EjecutarBackupWorkouts(Workouts workouts) {
        this.workouts = workouts;
    }

    /**
     * Inicia el proceso de backup y le envia los workouts.
     * Lee los mensajes del proceso y espera hasta que termine.
     */
    @Override
    public void run() {
        BufferedReader br = null;
        ObjectOutputStream out = null;

        try {
            Process proceso = new ProcessBuilder(
                            ProcesoUtils.JAVA,
                            "-classpath",
                            ProcesoUtils.CLASSPATH,
                            "org.elorrieta.gym.backup.ProcesoBackupWorkouts")
                    .redirectErrorStream(true)
                    .start();

            out = new ObjectOutputStream(proceso.getOutputStream());
            out.writeObject(workouts);
            out.flush();

            br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

            String linea;
            while ((linea = br.readLine()) != null) {
                LOGGER.info("Backup workouts: {}", linea);
            }

            int codigo = proceso.waitFor();
            LOGGER.info("Backup workouts process finished with code {}", codigo);

        } catch (IOException e) {
            LOGGER.error("Could not execute the workouts backup process", e);

        } catch (InterruptedException e) {
            LOGGER.error("Workouts backup process interrupted", e);
            currentThread().interrupt();

        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                LOGGER.error("Error closing the backup output", e);
            }

            try {
                if (out != null) {
                    out.close();
                }
            } catch (IOException e) {
                LOGGER.error("Error closing the backup output", e);
            }
        }
    }
}
