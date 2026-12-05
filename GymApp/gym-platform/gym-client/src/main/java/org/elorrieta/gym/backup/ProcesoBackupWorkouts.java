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
package org.elorrieta.gym.backup;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.elorrieta.gym.model.Backup;
import org.elorrieta.gymcommon.modelo.Workouts;

/**
 * Proceso independiente que guarda una copia de seguridad
 * de los workouts recibidos desde otro proceso.
 * Utiliza ObjectInputStream para recibir los datos.
 */
public class ProcesoBackupWorkouts {
    public static void main(String[] args) {
        int codigo = 0;
        ObjectInputStream in = null;
        try {
            in = new ObjectInputStream(System.in);
            Workouts workouts = (Workouts) in.readObject();
            Backup.guardarWorkouts(workouts);
            System.out.println("OK: backup de workouts guardado");
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: falta la clase " + e.getMessage() + " en el classpath");
            codigo = 1;
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
            codigo = 1;
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
        }

        System.exit(codigo);
    }
}
