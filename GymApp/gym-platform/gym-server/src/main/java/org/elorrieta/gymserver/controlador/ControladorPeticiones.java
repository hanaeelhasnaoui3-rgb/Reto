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
package org.elorrieta.gymserver.controlador;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.elorrieta.gymserver.modelo.AccesoDatosException;
import org.elorrieta.gymserver.modelo.Respuesta;
import org.elorrieta.gymserver.modelo.dao.HistorialDAO;
import org.elorrieta.gymserver.modelo.dao.SerieDao;
import org.elorrieta.gymserver.modelo.dao.UsuarioDao;
import org.elorrieta.gymserver.modelo.dao.WorkoutDao;
import org.elorrieta.gymserver.util.enums.Mensajes;
import org.elorrieta.gymserver.util.enums.Operacion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controla las peticiones que recibe el servidor. Identifica cada operacion, llama al metodo correspondiente y devuelve
 * una respuesta al cliente.
 */
public class ControladorPeticiones {

    public static final String EMAIL_NO_VALIDO = "Email no válido";
    private static final Logger LOGGER = LoggerFactory.getLogger(ControladorPeticiones.class.getName());
    private static final String CLAVE_ACCION = "accion";
    private static final int NIVEL_INICIAL = 0;

    private final SerieDao serieDao = new SerieDao();
    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final WorkoutDao workoutDao = new WorkoutDao();
    private final ControladorProgreso controladorProgreso = new ControladorProgreso();
    private final Gson gson = new Gson();

    /**
     * Recibe una peticion del cliente y comprueba su accion.
     *
     * @param peticion peticion recibida en formato JSON
     * @return respuesta con el resultado de la peticion
     */
    public Respuesta procesar(JsonObject peticion) {
        Respuesta respuesta = Respuesta.error(Mensajes.PETICION_NO_VALIDA.getMsg());

        if (peticion != null && peticion.has(CLAVE_ACCION)) {
            String texto = peticion.get(CLAVE_ACCION).getAsString();
            Operacion operacion = Operacion.fromString(texto);
            LOGGER.info("Action received: {}", texto);

            if (operacion == null) {
                respuesta = Respuesta.error(Mensajes.ACCION_DESCONOCIDA.getMsg(texto));
            } else {
                respuesta = ejecutar(operacion, peticion);
            }
        }

        return respuesta;
    }

    /**
     * Ejecuta el metodo correspondiente a cada operacion.
     *
     * @param operacion operacion solicitada por el cliente
     * @param peticion datos recibidos del cliente
     * @return respuesta de la operacion
     */
    private Respuesta ejecutar(Operacion operacion, JsonObject peticion) {
        Respuesta respuesta;

        switch (operacion) {
            case LOGIN:
                respuesta = login(getStringValue(peticion, "email"), getStringValue(peticion, "contrasena"));
                break;

            case REGISTRO:
                respuesta = registrar(peticion);
                break;

            case OBTENER_SERIES:
                respuesta = obtenerSeries(peticion);
                break;

            case OBTENER_WORKOUTS:
                respuesta = obtenerWorkouts(peticion);
                break;

            case ACTUALIZAR_PERFIL:
                respuesta = actualizarPerfil(peticion);
                break;

            case OBTENER_HISTORIAL:
                respuesta = getHistory(peticion);
                break;

            case OBTENER_PROGRESO:
                respuesta = obtenerProgreso(peticion);
                break;

            case OBTENER_CATALOGO:
                respuesta = obtenerCatalogo();
                break;

            case GUARDAR_HISTORIAL:
                respuesta = guardarHistorial(peticion);
                break;

            case GUARDAR_PROGRESO:
                respuesta = guardarProgreso(peticion);
                break;

            default:
                respuesta = Respuesta.error(Mensajes.PETICION_NO_VALIDA.getMsg());
                break;
        }

        return respuesta;
    }

    /**
     * Guarda el progreso actual de un usuario.
     *
     * @param peticion datos del usuario y su progreso
     * @return respuesta con el resultado del guardado
     */
    private Respuesta guardarProgreso(JsonObject peticion) {
        Respuesta respuesta;
        String email = getStringValue(peticion, "email").trim();

        if (email.isEmpty()) {
            respuesta = Respuesta.error(EMAIL_NO_VALIDO);
        } else {
            SesionActual sesion = gson.fromJson(peticion.get("progreso"), SesionActual.class);

            if (sesion == null) {
                respuesta = Respuesta.error("Progreso no válido");
            } else {
                respuesta = controladorProgreso.guardarProgreso(email, sesion);
            }
        }

        return respuesta;
    }

    /**
     * Guarda un entrenamiento en el historial del usuario. Despues comprueba si debe actualizar su nivel.
     *
     * @param peticion datos del usuario y del entrenamiento
     * @return respuesta con el nivel del usuario o un error
     */
    private Respuesta guardarHistorial(JsonObject peticion) {
        Respuesta respuesta;

        try {
            String email = getStringValue(peticion, "email").trim();

            if (email.isEmpty()) {
                respuesta = Respuesta.error(EMAIL_NO_VALIDO);
            } else {
                HistorialDTO dto = gson.fromJson(peticion.get("historial"), HistorialDTO.class);
                HistorialDAO.guardarHistorial(email, dto);

                Usuario usuario = actualizarNivel(email, dto);

                if (usuario != null) {
                    respuesta = Respuesta.okNivel(usuario.getNivel());
                } else {
                    respuesta = Respuesta.error("Usuario no encontrado");
                }
            }

        } catch (AccesoDatosException e) {
            LOGGER.error("Error guardando historial", e);
            respuesta = Respuesta.error("Error al guardar historial");
        }

        return respuesta;
    }

    /**
     * Aumenta el nivel del usuario si ha completado todos los ejercicios del entrenamiento.
     *
     * @param email email del usuario
     * @param historial datos del entrenamiento guardado
     * @return usuario con su nivel actualizado si corresponde
     * @throws AccesoDatosException si falla el acceso a los datos
     */
    private Usuario actualizarNivel(String email, HistorialDTO historial) throws AccesoDatosException {
        Usuario usuario = usuarioDao.buscarPorEmail(email);

        if (usuario != null && historial.getEjerciciosCompletados() == historial.getTotalEjercicios()) {
            int nuevoNivel = usuario.getNivel() + 1;

            Map<String, Object> cambios = new HashMap<>();
            cambios.put("nivel", nuevoNivel);

            if (usuarioDao.actualizar(email, cambios)) {
                usuario.setNivel(nuevoNivel);
            } else {
                throw new AccesoDatosException("No se pudo actualizar el nivel", null);
            }
        }

        return usuario;
    }

    /**
     * Obtiene el catalogo completo de workouts.
     *
     * @return respuesta con el catalogo o un error
     */
    private Respuesta obtenerCatalogo() {
        Respuesta respuesta;

        try {
            Workouts catalogo = workoutDao.listarCatalogoCompleto();
            respuesta = Respuesta.okWorkouts(catalogo);
        } catch (AccesoDatosException e) {
            LOGGER.error("Error al obtener el catalogo completo", e);
            respuesta = Respuesta.error("Error al consultar el catalogo");
        }

        return respuesta;
    }

    /**
     * Obtiene el progreso guardado de un usuario.
     *
     * @param peticion peticion con el email del usuario
     * @return respuesta con el progreso o un error
     */
    private Respuesta obtenerProgreso(JsonObject peticion) {
        Respuesta respuesta;
        String email = getStringValue(peticion, "email").trim();

        if (email.isEmpty()) {
            respuesta = Respuesta.error(EMAIL_NO_VALIDO);
        } else {
            respuesta = controladorProgreso.obtenerProgreso(email);
        }

        return respuesta;
    }

    /**
     * Obtiene los workouts disponibles para el nivel indicado.
     *
     * @param peticion peticion con el nivel del usuario
     * @return respuesta con los workouts o un error
     */
    private Respuesta obtenerWorkouts(JsonObject peticion) {
        Respuesta respuesta;

        try {
            int nivelUsuario = peticion.get("nivel").getAsInt();

            if (nivelUsuario < 0) {
                respuesta = Respuesta.error("Nivel no válido");
            } else {
                Workouts workouts = workoutDao.listarWorkouts(nivelUsuario);
                respuesta = Respuesta.okWorkouts(workouts);
            }
        } catch (AccesoDatosException e) {
            LOGGER.error("Error al obtener workouts", e);
            respuesta = Respuesta.error("Error al consultar los workouts");
        }

        return respuesta;
    }

    /**
     * Obtiene las series de un ejercicio de un workout.
     *
     * @param peticion peticion con los identificadores del workout y ejercicio
     * @return respuesta con las series o un error
     */
    private Respuesta obtenerSeries(JsonObject peticion) {
        Respuesta respuesta;

        try {
            int workoutId = peticion.get("workoutId").getAsInt();
            int ejercicioId = peticion.get("ejercicioId").getAsInt();

            if (workoutId <= 0 || ejercicioId <= 0) {
                respuesta = Respuesta.error("IDs no válidos");
            } else {
                List<Serie> series = serieDao.obtenerSeries(workoutId, ejercicioId);
                respuesta = Respuesta.okSeries(series);
            }

        } catch (AccesoDatosException e) {
            LOGGER.error("Error al obtener series", e);
            respuesta = Respuesta.error("Error al consultar las series");
        }

        return respuesta;
    }

    /**
     * Comprueba el email y la contrasena del usuario.
     *
     * @param email email del usuario
     * @param contrasena contrasena recibida para comprobar
     * @return respuesta con el usuario o un error
     */
    private Respuesta login(String email, String contrasena) {
        Respuesta respuesta = Respuesta.error(Mensajes.CREDENCIALES_INVALIDAS.getMsg());

        try {
            Usuario usuario = usuarioDao.buscarPorEmail(normalizar(email));

            if (usuario != null && contrasena.equals(usuario.getContrasena())) {
                respuesta = Respuesta.okUsuario(usuario);
            }
        } catch (AccesoDatosException e) {
            LOGGER.error("Login failed because of the database", e);
            respuesta = Respuesta.error(Mensajes.ERROR_SERVIDOR.getMsg());
        }

        return respuesta;
    }

    /**
     * Busca el historial de entrenamientos de un usuario.
     *
     * @param peticion peticion con el email del usuario
     * @return respuesta con el historial o un error
     */
    private Respuesta getHistory(JsonObject peticion) {
        Respuesta respuesta;

        try {
            String email = getStringValue(peticion, "email").trim();
            List<HistorialDTO> history = HistorialDAO.getHistorialUsuario(email);

            if (history.isEmpty()) {
                respuesta = Respuesta.error(Mensajes.HISTORIAL_VACIO.getMsg());
            } else {
                respuesta = Respuesta.okHistorial(history);
            }
        } catch (AccesoDatosException e) {
            LOGGER.error("Error al cargar el historial", e);
            respuesta = Respuesta.error(Mensajes.ERROR_SERVIDOR.getMsg());
        }

        return respuesta;
    }

    /**
     * Registra un nuevo usuario con nivel inicial cero. Comprueba que los datos esten completos y el email no exista.
     *
     * @param peticion peticion con los datos del usuario
     * @return respuesta con el usuario registrado o un error
     */
    private Respuesta registrar(JsonObject peticion) {
        Usuario usuario = gson.fromJson(peticion, Usuario.class);
        Respuesta respuesta;

        if (!datosCompletos(usuario)) {
            respuesta = Respuesta.error(Mensajes.CAMPOS_VACIOS.getMsg());
        } else {
            try {
                usuario.setEmail(normalizar(usuario.getEmail()));
                usuario.setNivel(NIVEL_INICIAL);

                if (usuarioDao.buscarPorEmail(usuario.getEmail()) == null) {
                    usuarioDao.insertar(usuario);
                    usuario.setContrasena(null);
                    respuesta = Respuesta.okUsuario(usuario);
                } else {
                    respuesta = Respuesta.error(Mensajes.USUARIO_YA_EXISTE.getMsg());
                }
            } catch (AccesoDatosException e) {
                LOGGER.error("Register failed because of the database", e);
                respuesta = Respuesta.error(Mensajes.ERROR_SERVIDOR.getMsg());
            }
        }

        return respuesta;
    }

    /**
     * Actualiza los datos del perfil de un usuario. La contrasena solo se cambia si se recibe un valor.
     *
     * @param peticion peticion con los datos del perfil
     * @return respuesta con el usuario actualizado o un error
     */
    private Respuesta actualizarPerfil(JsonObject peticion) {
        String email = normalizar(getStringValue(peticion, "email"));
        String nombre = getStringValue(peticion, "nombre").trim();
        String apellidos = getStringValue(peticion, "apellidos").trim();
        String fecha = getStringValue(peticion, "fechaNacimiento").trim();
        Respuesta respuesta;

        if (StringUtils.isAnyBlank(email, nombre, apellidos, fecha)) {
            respuesta = Respuesta.error(Mensajes.CAMPOS_VACIOS.getMsg());
        } else {
            Map<String, Object> cambios = new HashMap<>();
            cambios.put("nombre", nombre);
            cambios.put("apellidos", apellidos);
            cambios.put("fechaNacimiento", fecha);

            // La contrasena solo se cambia si viene en la peticion
            String contrasena = getStringValue(peticion, "contrasena");

            if (peticion.has("contrasena") && StringUtils.isNotBlank(contrasena)) {
                cambios.put("contrasena", contrasena);
            }

            try {
                if (usuarioDao.actualizar(email, cambios)) {
                    Usuario actualizado = usuarioDao.buscarPorEmail(email);

                    if (actualizado != null) {
                        actualizado.setContrasena(null); // nunca se devuelve la contrasena
                        respuesta = Respuesta.okUsuario(actualizado);
                    } else {
                        respuesta = Respuesta.error(Mensajes.USUARIO_NO_ENCONTRADO.getMsg());
                    }
                } else {
                    respuesta = Respuesta.error(Mensajes.USUARIO_NO_ENCONTRADO.getMsg());
                }
            } catch (AccesoDatosException e) {
                LOGGER.error("No se pudo actualizar el perfil debido a la base de datos", e);
                respuesta = Respuesta.error(Mensajes.ERROR_SERVIDOR.getMsg());
            }
        }

        return respuesta;
    }

    /**
     * Comprueba que los campos obligatorios del usuario tengan datos.
     *
     * @param usuario usuario que se quiere comprobar
     * @return true si los campos estan completos o false si falta alguno
     */
    private boolean datosCompletos(Usuario usuario) {
        return StringUtils.isNotBlank(usuario.getNombre())
                && StringUtils.isNotBlank(usuario.getApellidos())
                && StringUtils.isNotBlank(usuario.getEmail())
                && StringUtils.isNotBlank(usuario.getContrasena())
                && StringUtils.isNotBlank(usuario.getFechaNacimiento());
    }

    /**
     * Quita los espacios y convierte el email a minusculas.
     *
     * @param email email que se quiere normalizar
     * @return email normalizado
     */
    private String normalizar(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    /**
     * Obtiene el valor de un campo de la peticion JSON.
     *
     * @param peticion peticion recibida
     * @param clave nombre del campo que se quiere leer
     * @return valor del campo o texto vacio si no existe
     */
    private String getStringValue(JsonObject peticion, String clave) {
        String valor = "";

        if (peticion.has(clave)) {
            valor = peticion.get(clave).getAsString();
        }

        return valor;
    }
}
