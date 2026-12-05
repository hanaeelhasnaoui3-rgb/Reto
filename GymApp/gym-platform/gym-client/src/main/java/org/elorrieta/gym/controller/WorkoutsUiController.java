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
package org.elorrieta.gym.controller;

import java.io.IOException;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import org.elorrieta.gym.model.*;
import org.elorrieta.gym.ui.WorkoutsUi;
import org.elorrieta.gym.utils.UiUtils;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gym.utils.enums.Pantalla;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workout;
import org.elorrieta.gymcommon.modelo.Workouts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controlador de la pantalla de workouts.
 * Permite cargar, filtrar y seleccionar workouts.
 * Tambien permite empezar un ejercicio y navegar a otras pantallas.
 */
public class WorkoutsUiController extends BaseController implements ListSelectionListener, IControladorActivable {

    private static final Logger LOGGER = LoggerFactory.getLogger(WorkoutsUiController.class.getName());

    private WorkoutsUi ventana;
    private ConexionServidor conexion = new ConexionServidor();
    private boolean cargandoWorkouts = false;

    /**
     * Crea el controlador y configura los botones y eventos de la pantalla.
     *
     * @param manager gestor de las pantallas
     * @param ventana pantalla de workouts
     */
    public WorkoutsUiController(PanelManager manager, WorkoutsUi ventana) {
        super(manager);
        this.ventana = ventana;

        addListeners(ventana.getCabecera().getBtnHistorico(), Accion.HISTORICO);
        addListeners(ventana.getCabecera().getBtnPerfil(), Accion.PERFIL);
        addListeners(ventana.getCabecera().getBtnAtras(), Accion.ATRAS);
        addListeners(ventana.getPanel_ejercicios().getBtnEmpezar(), Accion.EMPEZAREJERCIOS);

        ventana.getListaWorkouts().addListSelectionListener(this);

        ventana.getComboBox().setActionCommand(Accion.FILTRAR.toString());
        ventana.getComboBox().addActionListener(this);
    }

    /**
     * Ejecuta la accion seleccionada por el usuario.
     *
     * @param comando accion que se quiere ejecutar
     */
    @Override
    protected void ejecutar(Accion comando) {
        switch (comando) {
            case HISTORICO:
                manager.navegarA(Pantalla.HISTORIAL);
                break;

            case PERFIL:
                manager.navegarA(Pantalla.PERFIL);
                break;

            case ATRAS:
                SesionUsuario.getInstancia().cerrarSesion();
                manager.navegarA(Pantalla.LOGIN);
                break;

            case EMPEZAREJERCIOS:
                empezarEjercicio();
                break;

            case FILTRAR:
                filtrarWorkouts();
                break;

            default:
                break;
        }
    }

    /**
     * Filtra los workouts segun el nivel seleccionado.
     */
    private void filtrarWorkouts() {
        if (!cargandoWorkouts && ventana.getComboBox().getSelectedItem() != null) {
            ventana.filtrarWorkouts();
        }
    }

    /**
     * Comprueba el workout seleccionado e inicia sus ejercicios.
     * Muestra un aviso si no hay workout o no tiene ejercicios.
     */
    private void empezarEjercicio() {
        Workout workout = ventana.getListaWorkouts().getSelectedValue();

        if (workout == null) {
            UiUtils.mostrarWarning(ventana, Mensajes.SELECCIONA_WORKOUT);
        } else if (workout.getEjercicios() == null || workout.getEjercicios().isEmpty()) {
            UiUtils.mostrarWarning(ventana, Mensajes.WORKOUT_SIN_EJERCICIOS);
        } else {
            try {
                int workoutId = Integer.parseInt(workout.getId());

                EjercicioUiController controlador =
                        manager.getControlador(Pantalla.EJERCICIO, EjercicioUiController.class);

                controlador.iniciarWorkout(workout, workoutId);
                manager.navegarA(Pantalla.EJERCICIO);

            } catch (NumberFormatException ex) {
                UiUtils.mostrarError(ventana, Mensajes.WORKOUT_ID_INVALIDO);
            }
        }
    }

    /**
     * Detecta cuando el usuario cambia el workout seleccionado.
     *
     * @param e evento de seleccion de la lista
     */
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            mostrarEjercicios();
        }
    }

    /**
     * Muestra los ejercicios del workout seleccionado.
     */
    private void mostrarEjercicios() {
        Workout workout = ventana.getListaWorkouts().getSelectedValue();
        ventana.getPanel_ejercicios().mostrarWorkout(workout);
    }

    /**
     * Carga los workouts del usuario segun su nivel.
     * Tambien carga el progreso guardado del usuario.
     */
    private void cargarWorkouts() {
        Usuario usuario = SesionUsuario.getInstancia().getUsuario();

        if (usuario == null) {
            UiUtils.mostrarError(ventana, Mensajes.SIN_USUARIO);
        } else {
            Workouts workouts = getWorkouts(usuario);

            if (workouts == null) {
                UiUtils.mostrarError(ventana, Mensajes.ERROR_CARGAR_WORKOUTS);
            } else {
                mostrarListaWorkouts(workouts.filtrarHastaNivel(usuario.getNivel()));
                cargarProgreso(usuario);
            }
        }
    }

    /**
     * Obtiene los workouts del servidor.
     * Si falla la conexion, intenta leerlos del backup.
     *
     * @param usuario usuario conectado
     * @return lista de workouts o null si no se pueden cargar
     */
    private Workouts getWorkouts(Usuario usuario) {
        Workouts workouts;
        Respuesta respuesta = conexion.obtenerWorkouts(usuario.getNivel());

        if (respuesta != null && respuesta.isOk() && respuesta.getWorkouts() != null) {
            workouts = respuesta.getWorkouts();
            backupWorkouts(respuesta.getWorkouts());
        } else {
            workouts = leerWorkoutsOffline();
        }

        return workouts;
    }

    /**
     * Lee los workouts guardados en el archivo de backup.
     *
     * @return lista de workouts o null si ocurre un error
     */
    private Workouts leerWorkoutsOffline() {
        Workouts workouts = null;

        try {
            workouts = Backup.leerWorkouts();
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.error("Could not read the workouts backup", e);
        }

        return workouts;
    }

    /**
     * Inicia el hilo que guarda el backup de los workouts.
     * Solo lo ejecuta una vez por sesion.
     *
     * @param workouts lista de workouts que se va a guardar
     */
    private void backupWorkouts(Workouts workouts) {
        if (!SesionUsuario.getInstancia().isBackupDone()) {
            EjecutarBackupWorkouts backupWorkouts = new EjecutarBackupWorkouts(workouts);
            backupWorkouts.start();
            SesionUsuario.getInstancia().setBackupDone(true);
        }
    }

    /**
     * Muestra los workouts en la lista de la pantalla.
     *
     * @param workouts lista de workouts que se va a mostrar
     */
    private void mostrarListaWorkouts(Workouts workouts) {
        cargandoWorkouts = true;
        ventana.mostrarWorkouts(workouts.getWorkouts());
        cargandoWorkouts = false;
    }

    /**
     * Busca el progreso guardado del usuario.
     * Selecciona el workout y el ejercicio donde se quedo.
     *
     * @param usuario usuario conectado
     */
    private void cargarProgreso(Usuario usuario) {
        Respuesta respuestaProgreso = conexion.obtenerProgreso(usuario.getEmail());
        boolean progresoEncontrado = false;

        if (respuestaProgreso != null && respuestaProgreso.isOk()) {
            SesionActual progreso = respuestaProgreso.getProgreso();

            if (progreso != null) {
                progresoEncontrado = true;
                seleccionarWorkoutGuardado(progreso.getWorkoutId());

                if ("WORKOUT_COMPLETADO".equals(progreso.getEstado())) {
                    if (ventana.getListaWorkouts().getModel().getSize() > 0) {
                        ventana.getListaWorkouts().setSelectedIndex(0);
                    }
                } else {
                    ventana.getPanel_ejercicios().seleccionarEjercicioGuardado(progreso.getEjercicioActual());
                }
            }
        }

        if (!progresoEncontrado && ventana.getListaWorkouts().getModel().getSize() > 0) {
            ventana.getListaWorkouts().setSelectedIndex(0);
        }
    }

    /**
     * Busca y selecciona un workout de la lista usando su ID.
     *
     * @param workoutId identificador del workout guardado
     */
    private void seleccionarWorkoutGuardado(int workoutId) {
        System.out.println("Buscando workout ID: " + workoutId);
        boolean encontrado = false;

        for (int i = 0; i < ventana.getListaWorkouts().getModel().getSize() && !encontrado; i++) {
            Workout workout = ventana.getListaWorkouts().getModel().getElementAt(i);

            System.out.println("Workout disponible: " + workout.getId() + " - " + workout.getNombre());

            if (String.valueOf(workoutId).equals(String.valueOf(workout.getId()))) {
                ventana.getListaWorkouts().setSelectedIndex(i);
                ventana.getListaWorkouts().ensureIndexIsVisible(i);

                System.out.println("Workout seleccionado: " + workout.getNombre());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Workout no encontrado: " + workoutId);
        }
    }

    /**
     * Carga los workouts cada vez que se muestra la pantalla.
     */
    @Override
    public void onMostrar() {
        cargarWorkouts();
    }
}
