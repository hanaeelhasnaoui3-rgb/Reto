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
package org.elorrieta.gymserver.vista;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase que inicia el servidor y espera conexiones de clientes. Crea un hilo para atender a cada cliente que se
 * conecta.
 */
public class Servidor {

    private static final Logger LOGGER = LoggerFactory.getLogger(Servidor.class.getName());

    private final int puerto;

    /**
     * Crea el servidor con el puerto indicado.
     *
     * @param puerto puerto donde escucha el servidor
     */
    public Servidor(int puerto) {
        this.puerto = puerto;
    }

    /**
     * Inicia el servidor y espera conexiones de clientes. Por cada cliente conectado, crea y arranca un HiloCliente. Al
     * terminar, cierra el ServerSocket.
     */
    public void run() {
        ServerSocket serverSocket = null;

        try {
            serverSocket = new ServerSocket(puerto);
            LOGGER.info("Server started on port {}", puerto);

            while (!serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                new HiloCliente(socket).start();
            }

        } catch (IOException e) {
            LOGGER.error("Error IO: ", e);

        } finally {
            try {
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (IOException e) {
                LOGGER.error("Error IO: ", e);
            }
        }
    }
}
