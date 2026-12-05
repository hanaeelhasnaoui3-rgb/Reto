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

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import org.elorrieta.gym.model.ConexionServidor;
import org.elorrieta.gym.model.Respuesta;
import org.elorrieta.gym.model.SesionUsuario;
import org.elorrieta.gym.ui.EjercicioUi;
import org.elorrieta.gym.ui.SerieUi;
import org.elorrieta.gym.utils.CalculadoraEjercicio;
import org.elorrieta.gym.utils.CalculadoraHistorial;
import org.elorrieta.gym.utils.GestorCronometros;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Estado;
import org.elorrieta.gym.utils.enums.Pantalla;
import org.elorrieta.gymcommon.modelo.Ejercicio;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Serie;
import org.elorrieta.gymcommon.modelo.SesionActual;
import org.elorrieta.gymcommon.modelo.Usuario;
import org.elorrieta.gymcommon.modelo.Workout;

/**
 * Controla la pantalla de ejercicios.
 */
public class EjercicioUiController implements ActionListener {

    private final ConexionServidor conexion = new ConexionServidor();
    private final GestorCronometros cronometros;

    private PanelManager manager;
    private EjercicioUi ventana;

    private Ejercicio ejercicioActual;
    private Workout workoutActual;

    private int workoutId;
    private int indiceEjercicioActual;
    private int serieActual;
    private int ejerciciosCompletados;
    private int serieGuardada;

    private boolean guardandoHistorial = false;
    private boolean enDescanso = false;
    private boolean enPreparacion = false;

    private Estado estado = Estado.INICIAL;

    private ArrayList<String> ejerciciosRealizados = new ArrayList<>();

    /**
     * Crea el controlador de ejercicios.
     *
     * @param manager gestor de pantallas
     * @param ventana pantalla de ejercicios
     */
    public EjercicioUiController(PanelManager manager, EjercicioUi ventana) {

        this.manager = manager;
        this.ventana = ventana;

        cronometros = new GestorCronometros(this);

        addListeners(ventana.getBtnIniciar(), Accion.INICIAR);
        addListeners(ventana.getBtnSalir(), Accion.SALIR);
        addListeners(ventana.getCabecera().getBtnPerfil(), Accion.PERFIL);
        addListeners(ventana.getCabecera().getBtnHistorico(), Accion.HISTORICO);
        addListeners(ventana.getCabecera().getBtnAtras(), Accion.ATRAS);
    }

    /**
     * Asigna una accion a un boton.
     *
     * @param boton  boton de la pantalla
     * @param accion accion del boton
     */
    private void addListeners(JButton boton, Accion accion) {

        boton.setActionCommand(accion.toString());
        boton.addActionListener(this);
    }

    /**
     * Controla los botones y eventos de tiempo.
     *
     * @param e evento recibido
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        String comando = e.getActionCommand();

        switch (comando) {
            case "INICIAR":
                gestionBotonPrincipal();
                break;

            case "SALIR":
                finalizarWorkout();

                break;
            case "PERFIL":
                abrirPantalla(Pantalla.PERFIL);
                break;

            case "HISTORICO":
                abrirPantalla(Pantalla.HISTORIAL);
                break;

            case "ATRAS":
                finalizarWorkout();
                break;

            case "ACTUALIZAR_WORKOUT":
                actualizarTiempoWorkout();
                break;

            case "ACTUALIZAR_EJERCICIO":
                actualizarTiempoEjercicio();
                break;

            case "ACTUALIZAR_SERIE":
                actualizarTiempoSerie();
                break;

            case "FIN_SERIE":
                System.out.println("Serie " + (serieActual + 1) + " terminada");
                iniciarDescanso();
                break;

            case "ACTUALIZAR_DESCANSO":
                actualizarDescanso();
                break;

            case "FIN_DESCANSO":
                pasarSiguienteSerie();
                break;

            case "ACTUALIZAR_PREPARACION":
                actualizarBoton();
                break;

            case "FIN_PREPARACION":
                enPreparacion = false;
                iniciarCronometroSerie();
                actualizarBoton();
                break;

            default:
                break;
        }
    }

    /**
     * Controla el inicio y pausa del ejercicio.
     */
    private void gestionBotonPrincipal() {

        if (ejercicioActual != null && ejercicioActual.getNumeroSeries() > 0) {

            switch (estado) {
                case INICIAL:
                    estado = Estado.EJECUTANDO;

                    cronometros.iniciarEjercicio();
                    cronometros.iniciarWorkout();

                    iniciarPreparacion();
                    actualizarBoton();
                    break;

                case EJECUTANDO:
                    estado = Estado.EN_PAUSA;

                    cronometros.pausarTodos();
                    actualizarBoton();
                    break;

                case EN_PAUSA:
                    estado = Estado.EJECUTANDO;

                    cronometros.reanudarEjercicio();
                    cronometros.reanudarWorkout();

                    if (enPreparacion) {

                        cronometros.reanudarPreparacion();

                    } else if (enDescanso) {

                        cronometros.reanudarDescanso();

                    } else {

                        cronometros.reanudarSerie();
                    }

                    actualizarBoton();
                    break;

                case FINALIZADO:
                    siguienteEjercicio();
                    break;

                default:
                    break;
            }

        } else {

            System.out.println("No hay ningun ejercicio cargado");
        }
    }

    /**
     * Actualiza el boton principal.
     */
    private void actualizarBoton() {

        switch (estado) {
            case INICIAL:
                ventana.getBtnIniciar().setText("Iniciar");

                ventana.getBtnIniciar().setBackground(new Color(40, 155, 85));
                break;

            case EJECUTANDO:
                if (enPreparacion) {

                    ventana.getBtnIniciar()
                            .setText("Preparacion " + cronometros.getSegundosPreparacion() + "s - Pausar");

                } else {

                    ventana.getBtnIniciar().setText("Pausar");
                }

                ventana.getBtnIniciar().setBackground(new Color(220, 150, 40));
                break;

            case EN_PAUSA:
                ventana.getBtnIniciar().setText("Reanudar");

                ventana.getBtnIniciar().setBackground(new Color(40, 155, 85));
                break;

            case FINALIZADO:
                ventana.getBtnIniciar().setText("Siguiente ejercicio");

                ventana.getBtnIniciar().setBackground(new Color(40, 110, 200));
                break;

            default:
                break;
        }
    }

    /**
     * Muestra el tiempo total del workout.
     */
    private void actualizarTiempoWorkout() {

        String tiempo = CalculadoraEjercicio.formatearTiempo(cronometros.getSegundosWorkout());

        ventana.getLblTiempoWorkout().setText(tiempo);
    }

    /**
     * Muestra el tiempo del ejercicio.
     */
    private void actualizarTiempoEjercicio() {

        String tiempo = CalculadoraEjercicio.formatearTiempo(cronometros.getSegundosEjercicio());

        ventana.getLblTiempoEjercicio().setText(tiempo);
    }

    /**
     * Inicia el tiempo de la serie.
     */
    private void iniciarCronometroSerie() {

        enDescanso = false;

        destacarSerieActual();

        cronometros.iniciarSerie(5);
    }

    /**
     * Actualiza el tiempo de la serie.
     */
    private void actualizarTiempoSerie() {
        SerieUi panel = ventana.getPanelSerie(serieActual);
        if (panel != null) {
            panel.actualizarTiempoSerie(cronometros.getSegundosSerie());
        }
    }

    /**
     * Inicia el descanso de la serie.
     */
    private void iniciarDescanso() {
        enDescanso = true;
        cronometros.iniciarDescanso(5);
    }

    /**
     * Actualiza el tiempo del descanso.
     */
    private void actualizarDescanso() {
        SerieUi panel = ventana.getPanelSerie(serieActual);
        if (panel != null) {
            panel.actualizarDescanso(cronometros.getSegundosDescanso());
        }
    }

    /**
     * Inicia la preparacion antes de una serie.
     */
    private void iniciarPreparacion() {
        enPreparacion = true;
        enDescanso = false;
        cronometros.iniciarPreparacion(5);
        actualizarBoton();
    }

    /**
     * Pasa a la siguiente serie.
     */
    private void pasarSiguienteSerie() {
        serieActual++;
        if (serieActual < ejercicioActual.getNumeroSeries()) {
            iniciarPreparacion();
        } else {
            finalizarEjercicio();
        }
    }

    /**
     * Destaca la serie actual.
     */
    private void destacarSerieActual() {
        for (int i = 0; i < ejercicioActual.getNumeroSeries(); i++) {
            SerieUi panel = ventana.getPanelSerie(i);
            if (panel != null) {
                panel.destacar(i == serieActual);
            }
        }
    }

    /**
     * Finaliza el ejercicio actual.
     */
    private void finalizarEjercicio() {
        cronometros.pausarTodos();
        enPreparacion = false;
        enDescanso = false;
        estado = Estado.FINALIZADO;
        ejerciciosCompletados++;
        ejerciciosRealizados.add(ejercicioActual.getNombre());
        actualizarBoton();

        System.out.println("Ejercicio finalizado");
        if (ejerciciosCompletados == workoutActual.getNumeroEjercicios()) {
            finalizarWorkout();
        }
    }

    /**
     * Carga un ejercicio en pantalla.
     *
     * @param ejercicio ejercicio seleccionado
     */
    public void cargarEjercicio(Ejercicio ejercicio) {
        cronometros.reiniciarEjercicio();
        ejercicioActual = ejercicio;
        serieActual = 0;
        enPreparacion = false;
        enDescanso = false;
        estado = Estado.INICIAL;
        ventana.getLblTiempoEjercicio().setText("00:00");

        actualizarBoton();
        ArrayList<Serie> series = new ArrayList<>();

        if (ejercicio != null) {
            ventana.mostrarFotoEjercicio(ejercicio.getImagen());
            for (int i = 0; i < ejercicio.getNumeroSeries(); i++) {
                series.add(ejercicio.obtenerSerie(i));
            }
            System.out.println("ID: " + ejercicio.getId());
            System.out.println("Nombre: " + ejercicio.getNombre());
            System.out.println("Descripcion: " + ejercicio.getDescripcion());
            ventana.getLblNombreEjercicio().setText(ejercicio.getNombre());
            System.out.println("Descripcion: " + ejercicio.getDescripcion());
            ventana.getLblDescripcion().setText(ejercicio.getDescripcion());

        } else {
            ventana.mostrarFotoEjercicio(null);
            ventana.getLblNombreEjercicio().setText("");
            ventana.getLblDescripcion().setText("");
        }
        ventana.mostrarSeries(series);

        if (ejercicio == null || ejercicio.getNumeroSeries() == 0) {
            ventana.getBtnIniciar().setEnabled(false);
        } else {
            ventana.getBtnIniciar().setEnabled(true);
        }
    }

    /**
     * Carga las series del servidor.
     *
     * @param workoutId id del workout
     * @param ejercicio ejercicio seleccionado
     */
    private void cargarSeriesServidor(int workoutId, Ejercicio ejercicio) {
        ventana.getBtnIniciar().setEnabled(false);
        try {
            Respuesta respuesta = conexion.obtenerSeries(workoutId, ejercicio.getId());
            if (ejercicioActual == ejercicio) {
                if (respuesta.isOk() && respuesta.getSeries() != null) {
                    ArrayList<Serie> series = respuesta.getSeries();
                    ejercicio.setSeries(series);
                    ventana.mostrarSeries(series);
                    ventana.getBtnIniciar().setEnabled(!series.isEmpty());
                } else {
                    String error = respuesta.getError();
                    if (error == null) {
                        error = "No se pudieron cargar las series";
                    }
                    JOptionPane.showMessageDialog(ventana, error);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, "Error al cargar las series");
        }
    }

    /**
     * Inicia un workout.
     *
     * @param workout workout seleccionado
     * @param id      id del workout
     */
    public void iniciarWorkout(Workout workout, int id) {
        cronometros.reiniciarWorkout();
        actualizarTiempoWorkout();
        ejerciciosCompletados = 0;
        serieGuardada = 0;
        ejerciciosRealizados.clear();
        guardandoHistorial = false;
        workoutActual = workout;
        workoutId = id;
        indiceEjercicioActual = 0;
        Usuario usuario = SesionUsuario.getInstancia().getUsuario();

        if (workout != null
                && workout.getEjercicios() != null
                && !workout.getEjercicios().isEmpty()
                && usuario != null) {

            ventana.getBtnIniciar().setEnabled(false);
            try {
                Respuesta respuesta = conexion.obtenerProgreso(usuario.getEmail());
                if (respuesta.isOk()) {
                    SesionActual progreso = respuesta.getProgreso();
                    if (progreso != null && progreso.getWorkoutId() == id) {
                        for (int i = 0; i < workout.getEjercicios().size(); i++) {
                            if (workout.getEjercicios().get(i).getId() == progreso.getEjercicioActual()) {
                                indiceEjercicioActual = i;
                                ejerciciosCompletados = i;
                                serieGuardada = progreso.getSerieActual();
                            }
                        }
                    }

                    Ejercicio ejercicio = workout.getEjercicios().get(indiceEjercicioActual);
                    cargarEjercicioDesdeServidor(id, ejercicio);

                    if (serieGuardada >= 0 && serieGuardada < ejercicio.getNumeroSeries()) {
                        serieActual = serieGuardada;
                    }
                    destacarSerieActual();
                } else {
                    JOptionPane.showMessageDialog(ventana, "Error al obtener el progreso");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(ventana, "Error de conexion al obtener el progreso");
            }
        }
    }

    /**
     * Carga un ejercicio y sus series.
     *
     * @param workoutId id del workout
     *
     * @param ejercicio ejercicio seleccionado
     */
    public void cargarEjercicioDesdeServidor(int workoutId, Ejercicio ejercicio) {
        cargarEjercicio(ejercicio);
        if (ejercicio != null) {
            cargarSeriesServidor(workoutId, ejercicio);
        }
    }

    /**
     * Pasa al siguiente ejercicio.
     */
    private void siguienteEjercicio() {
        if (workoutActual != null && workoutActual.getEjercicios() != null) {
            int siguienteIndice = indiceEjercicioActual + 1;

            if (siguienteIndice < workoutActual.getEjercicios().size()) {
                indiceEjercicioActual = siguienteIndice;
                Ejercicio siguiente = workoutActual.getEjercicios().get(indiceEjercicioActual);
                cargarEjercicioDesdeServidor(workoutId, siguiente);
                guardarProgreso();
            } else {
                finalizarWorkout();
            }
        }
    }

    /**
     * Muestra los datos del ejercicio actual.
     */
    public void mostrarEjercicio() {
        if (ejercicioActual != null) {
            ventana.getLblNombreEjercicio().setText(ejercicioActual.getNombre());
            ventana.getLblDescripcion().setText(ejercicioActual.getDescripcion());
        }
    }

    /**
     * Calcula el porcentaje completado.
     *
     * @return porcentaje calculado
     */
    public int calcularPorcentajeCompletado() {
        int porcentaje = 0;
        if (workoutActual != null) {
            porcentaje =
                    CalculadoraEjercicio.calcularPorcentaje(ejerciciosCompletados, workoutActual.getNumeroEjercicios());
        }

        return porcentaje;
    }

    /**
     * Guarda el historial y muestra el resumen.
     */
    private void finalizarWorkout() {

        try {

            if (!guardandoHistorial && workoutActual != null) {

                guardandoHistorial = true;

                cronometros.pausarTodos();
                guardarProgreso();

                Usuario usuario = SesionUsuario.getInstancia().getUsuario();

                if (usuario != null) {

                    HistorialDTO historial = new HistorialDTO();

                    historial.setWorkoutId(workoutId);
                    historial.setNombreWorkout(workoutActual.getNombre());
                    historial.setNivel(workoutActual.getNivel());
                    historial.setFecha(LocalDateTime.now().toString());

                    historial.setTiempoReal(cronometros.getSegundosWorkout());
                    historial.setEjerciciosCompletados(ejerciciosCompletados);

                    historial.setTiempoPrevisto(
                            CalculadoraHistorial.calcularTiempoWorkout(workoutActual.getEjercicios()));

                    historial.setTotalEjercicios(workoutActual.getNumeroEjercicios());

                    if (ejerciciosCompletados == workoutActual.getNumeroEjercicios()) {

                        historial.setEstado("WORKOUT_COMPLETADO");

                    } else {

                        historial.setEstado("INCOMPLETO");
                    }

                    Respuesta respuesta = conexion.guardarHistorial(usuario, historial);

                    if (respuesta != null && respuesta.isOk()) {

                        System.out.println("Nivel recibido del servidor: " + respuesta.getNivel());

                        if (respuesta.getNivel() != null) {
                            usuario.setNivel(respuesta.getNivel());
                        }

                        System.out.println("Nivel en sesion: " + usuario.getNivel());

                        ResumenUiController resumen =
                                manager.getControlador(Pantalla.RESUMEN, ResumenUiController.class);

                        resumen.mostrarResumen(
                                ejerciciosCompletados,
                                workoutActual.getNumeroEjercicios(),
                                cronometros.getSegundosWorkout());

                        manager.navegarA(Pantalla.RESUMEN);

                    } else {

                        if (respuesta == null) {

                            JOptionPane.showMessageDialog(ventana, "Sin respuesta del servidor");

                        } else {

                            JOptionPane.showMessageDialog(ventana, respuesta.getError());
                        }
                    }

                } else {

                    JOptionPane.showMessageDialog(ventana, "No hay usuario conectado");
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(ventana, "Error al guardar el historial");

        } finally {

            guardandoHistorial = false;
        }
    }

    private void guardarProgreso() {
        Usuario usuario = SesionUsuario.getInstancia().getUsuario();

        if (usuario != null && ejercicioActual != null) {
            SesionActual progreso = new SesionActual();

            progreso.setWorkoutId(workoutId);
            progreso.setEjercicioActual(ejercicioActual.getId());
            progreso.setSerieActual(serieActual);
            progreso.setSegundosRestantes(cronometros.getSegundosSerie());
            progreso.setTiempoEjercicio(cronometros.getSegundosEjercicio());
            if (ejerciciosCompletados == workoutActual.getNumeroEjercicios()) {
                progreso.setEstado("WORKOUT_COMPLETADO");
            } else {
                progreso.setEstado(estado.toString());
            }
            progreso.setFechaActualizacion(LocalDateTime.now().toString());
            Respuesta respuesta = conexion.guardarProgreso(usuario.getEmail(), progreso);

            if (respuesta == null || !respuesta.isOk()) {
                if (respuesta == null) {
                    JOptionPane.showMessageDialog(ventana, "Sin respuesta del servidor");
                } else {
                    JOptionPane.showMessageDialog(ventana, respuesta.getError());
                }
            }
        }
    }

    /**
     * Abre otra pantalla si no hay un workout activo.
     *
     * @param pantalla pantalla de destino
     */
    private void abrirPantalla(Pantalla pantalla) {
        if (workoutActual != null) {
            JOptionPane.showMessageDialog(ventana, "Primero debes finalizar el entrenamiento.");
        } else {
            manager.navegarA(pantalla);
        }
    }
}
