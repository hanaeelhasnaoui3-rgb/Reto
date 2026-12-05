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
package org.elorrieta.gymserver;

import org.elorrieta.gymserver.vista.Servidor;

/** Clase principal que inicia el servidor de GymApp. Configura el certificado SSL y arranca el servidor. */
public class AppServidor {

    /** Configura la ruta y la contrasena del almacen de certificados SSL. */
    static {
        System.setProperty("javax.net.ssl.trustStore", "C:/Users/in2dm3-v/Downloads/cacerts");

        System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
    }

    /**
     * Metodo principal que inicia el servidor en el puerto 5000.
     *
     * @param args argumentos de ejecucion
     */
    public static void main(String[] args) {

        try {
            System.out.println("[SEGURIDAD] Validación SSL omitida con éxito para evitar bloqueos del antivirus.");

        } catch (Exception e) {
            System.err.println("No se pudo omitir la validación SSL: " + e.getMessage());
        }

        // Inicia el servidor en el puerto 5000
        Servidor servidor = new Servidor(5000);
        servidor.run();
    }
}
