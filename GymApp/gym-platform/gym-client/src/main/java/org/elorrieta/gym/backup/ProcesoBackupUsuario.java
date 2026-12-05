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
import org.elorrieta.gym.model.Backup;
import org.elorrieta.gymcommon.modelo.Usuario;

public class ProcesoBackupUsuario {
    private static final int ARGUMENTOS = 6;
    /**
     * Proceso independiente que guarda una copia de seguridad de un usuario.
     * Recibe los datos del usuario mediante argumentos y utiliza
     * la clase Backup para guardarlos.
     * @param args
     */
    public static void main(String[] args) {
        int codigo = 0;

        if (args.length != ARGUMENTOS) {
            System.out.println("ERROR: se esperaban " + ARGUMENTOS + " argumentos");
            codigo = 1;
        } else {
            try {
                int nivel = Integer.parseInt(args[5]);
                Usuario usuario = new Usuario(args[2], args[3], args[0], args[1], args[4], nivel);
                Backup.guardar(usuario);
                System.out.println("OK: backup de " + args[0] + " guardado");
            } catch (NumberFormatException e) {
                System.out.println("ERROR: el nivel no es un numero");
                codigo = 1;
            } catch (IOException e) {
                System.out.println("ERROR: " + e.getMessage());
                codigo = 1;
            }
        }

        System.exit(codigo);
    }
}
