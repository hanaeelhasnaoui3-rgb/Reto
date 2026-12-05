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

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import org.elorrieta.gymserver.controlador.ControladorPeticiones;
import org.elorrieta.gymserver.modelo.Respuesta;
import org.elorrieta.gymserver.util.enums.Mensajes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hilo que se encarga de atender a un cliente conectado al servidor. Recibe una peticion, la procesa y envia una
 * respuesta al cliente.
 */
public class HiloCliente extends Thread {

    private static final Logger LOGGER = LoggerFactory.getLogger(HiloCliente.class.getName());

    private final Socket socket;
    private final Gson gson = new Gson();
    private final ControladorPeticiones controlador = new ControladorPeticiones();

    /**
     * Crea un hilo para atender a un cliente.
     *
     * @param socket conexion con el cliente
     */
    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    /**
     * Recibe una peticion del cliente y envia la respuesta. Utiliza los flujos de entrada y salida del socket. Al
     * terminar, cierra la conexion.
     */
    @Override
    public void run() {
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            br = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

            bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));

            Respuesta respuesta = procesar(br.readLine());

            bw.write(gson.toJson(respuesta));
            bw.newLine();
            bw.flush();

        } catch (IOException e) {
            LOGGER.error("Error IO: ", e);

        } finally {
            cerrar(bw, br);
        }
    }

    /**
     * Convierte el mensaje recibido en una peticion JSON. Envia la peticion al controlador y obtiene la respuesta.
     *
     * @param linea mensaje recibido del cliente
     * @return respuesta del servidor o un mensaje de error
     */
    private Respuesta procesar(String linea) {
        Respuesta respuesta = Respuesta.error(Mensajes.MENSAJE_VACIO.getMsg());

        if (linea != null) {
            try {
                JsonObject peticion = JsonParser.parseString(linea).getAsJsonObject();
                respuesta = controlador.procesar(peticion);

            } catch (JsonParseException | IllegalStateException | UnsupportedOperationException e) {
                LOGGER.warn("Invalid message received: {}", e.getMessage());
                respuesta = Respuesta.error(Mensajes.MENSAJE_NO_VALIDO.getMsg());
            }
        }

        return respuesta;
    }

    /**
     * Cierra los flujos de entrada y salida y el socket.
     *
     * @param bw flujo de salida del cliente
     * @param br flujo de entrada del cliente
     */
    private void cerrar(BufferedWriter bw, BufferedReader br) {
        try {
            if (bw != null) {
                bw.close();
            }

            if (br != null) {
                br.close();
            }

            socket.close();

        } catch (IOException e) {
            LOGGER.error("Error IO: ", e);
        }
    }
}
