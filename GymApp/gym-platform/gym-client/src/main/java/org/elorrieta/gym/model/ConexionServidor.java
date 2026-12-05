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

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gym.utils.enums.Operacion;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Login;
import org.elorrieta.gymcommon.modelo.Registro;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConexionServidor {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConexionServidor.class.getName());

    private static final String CLAVE_ACCION = "accion";
    private static final int TIMEOUT = 30000;

    public static final String HOST = "localhost";
    public static final int PUERTO = 5000;
    private static final String CLAVE_EMAIL = "email";

    private final String ipServidor;
    private final int puertoServidor;
    private final Gson gson = new Gson();

    public ConexionServidor() {
        this(HOST, PUERTO);
    }

    public ConexionServidor(String ipServidor, int puertoServidor) {
        this.ipServidor = ipServidor;
        this.puertoServidor = puertoServidor;
    }

    /**
     * Registers a new user.
     *
     * @param registro the registration data
     * @return the server response
     */
    public Respuesta registrar(Registro registro) {
        return enviar(Operacion.REGISTRO, registro);
    }

    /**
     * Authenticates a user.
     *
     * @param login the login credentials
     * @return the server response
     */
    public Respuesta login(Login login) {
        return enviar(Operacion.LOGIN, login);
    }

    /**
     * Retrieves the sets for a specific exercise in a workout.
     *
     * @param workoutId the workout identifier
     * @param ejercicioId the exercise identifier
     * @return the server response containing the sets
     */
    public Respuesta obtenerSeries(int workoutId, int ejercicioId) {
        JsonObject datos = new JsonObject();
        datos.addProperty("workoutId", workoutId);
        datos.addProperty("ejercicioId", ejercicioId);

        return enviar(Operacion.OBTENER_SERIES, datos);
    }

    /**
     * Updates the user's profile.
     *
     * @param datos the profile data to update
     * @return the server response
     */
    public Respuesta actualizarPerfil(ActualizarPerfil datos) {
        return enviar(Operacion.ACTUALIZAR_PERFIL, datos);
    }

    /**
     * Retrieves workouts for the specified user level.
     *
     * @param nivelUsuario the user's level
     * @return the server response containing the workouts
     */
    public Respuesta obtenerWorkouts(int nivelUsuario) {
        JsonObject datos = new JsonObject();
        datos.addProperty("nivel", nivelUsuario);

        return enviar(Operacion.OBTENER_WORKOUTS, datos);
    }

    public Respuesta obtenerCatalogo() {
        JsonObject datos = new JsonObject();
        return enviar(Operacion.OBTENER_CATALOGO, datos);
    }

    /**
     * Retrieves the user's history.
     *
     * @param usuario the user whose history is requested
     * @return the server response containing the history
     */
    public Respuesta getHistorial(Usuario usuario) {
        return enviar(Operacion.OBTENER_HISTORIAL, usuario);
    }

    /**
     * Retrieves the user's progress.
     *
     * @param email the user's email address
     * @return the server response containing the progress
     */
    public Respuesta obtenerProgreso(String email) {
        JsonObject datos = new JsonObject();
        datos.addProperty(CLAVE_EMAIL, email);

        return enviar(Operacion.OBTENER_PROGRESO, datos);
    }

    /**
     * Saves the user's progress.
     *
     * @param email the user's email address
     * @param progreso the current session progress to save
     * @return the server response
     */
    public Respuesta guardarProgreso(String email, SesionActual progreso) {
        JsonObject datos = new JsonObject();
        datos.addProperty(CLAVE_EMAIL, email);
        datos.add("progreso", gson.toJsonTree(progreso));

        return enviar(Operacion.GUARDAR_PROGRESO, datos);
    }

    /**
     * Saves the user's history.
     *
     * @param usuario the user whose history is saved
     * @param historial the history data to save
     * @return the server response
     */
    public Respuesta guardarHistorial(Usuario usuario, HistorialDTO historial) {
        JsonObject datos = new JsonObject();
        datos.addProperty(CLAVE_EMAIL, usuario.getEmail());
        datos.add("historial", gson.toJsonTree(historial));

        return enviar(Operacion.GUARDAR_HISTORIAL, datos);
    }

    /**
     * Envía una petición JSON al servidor y recibe la respuesta.
     */
    private Respuesta enviar(Operacion operacion, Object datos) {
        JsonObject peticion = gson.toJsonTree(datos).getAsJsonObject();
        peticion.addProperty(CLAVE_ACCION, operacion.name());
        Respuesta respuesta = Respuesta.error(Mensajes.ERROR_CONEXION.getMsg());

        Socket socket = null;
        BufferedWriter bw = null;
        BufferedReader br = null;
        try {
            socket = new Socket(ipServidor, puertoServidor);
            socket.setSoTimeout(TIMEOUT);

            bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
            bw.write(gson.toJson(peticion));
            bw.newLine();
            bw.flush();

            br = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            String linea = br.readLine();
            if (linea != null) {
                respuesta = gson.fromJson(linea, Respuesta.class);
            }
        } catch (IOException | JsonParseException e) {
            LOGGER.error("Error talking to the server {}:{}", ipServidor, puertoServidor, e);
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    LOGGER.error("Error al cerrar BufferedWriter", e);
                }
            }

            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    LOGGER.error("Error al cerrar BufferedReader", e);
                }
            }

            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                    LOGGER.error("Error al cerrar Socket", e);
                }
            }
        }

        return respuesta;
    }
}
