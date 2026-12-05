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
package org.elorrieta.gym.utils;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Controla los tiempos del workout y de los ejercicios.
 */
public class GestorCronometros implements Runnable {

    private ActionListener controlador;

    private Thread hilo;
    private volatile boolean ejecutando;

    private boolean workoutActivo;
    private boolean ejercicioActivo;
    private boolean serieActiva;
    private boolean descansoActivo;
    private boolean preparacionActiva;

    private int segundosWorkout;
    private int segundosEjercicio;
    private int segundosSerie;
    private int segundosDescanso;
    private int segundosPreparacion;

    /**
     * Crea el gestor de cronometros.
     *
     * @param controlador controlador que recibe los eventos
     */
    public GestorCronometros(ActionListener controlador) {

        this.controlador = controlador;
        ejecutando = true;

        hilo = new Thread(this);
        hilo.start();
    }

    /**
     * Ejecuta los cronometros cada segundo.
     */
    @Override
    public void run() {

        while (ejecutando) {

            try {
                Thread.sleep(1000);

                if (ejecutando) {
                    actualizarCronometros();
                }

            } catch (InterruptedException e) {
                ejecutando = false;
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Actualiza los tiempos de los cronometros activos.
     */
    private synchronized void actualizarCronometros() {

        if (workoutActivo) {
            segundosWorkout++;
            avisar("ACTUALIZAR_WORKOUT");
        }

        if (ejercicioActivo) {
            segundosEjercicio++;
            avisar("ACTUALIZAR_EJERCICIO");
        }

        if (serieActiva) {

            segundosSerie--;
            avisar("ACTUALIZAR_SERIE");

            if (segundosSerie <= 0) {
                serieActiva = false;
                avisar("FIN_SERIE");
            }
        }

        if (descansoActivo) {

            segundosDescanso--;
            avisar("ACTUALIZAR_DESCANSO");

            if (segundosDescanso <= 0) {
                descansoActivo = false;
                avisar("FIN_DESCANSO");
            }
        }

        if (preparacionActiva) {

            segundosPreparacion--;
            avisar("ACTUALIZAR_PREPARACION");

            if (segundosPreparacion <= 0) {
                preparacionActiva = false;
                avisar("FIN_PREPARACION");
            }
        }
    }

    /**
     * Envia un evento al controlador.
     *
     * @param comando nombre del evento
     */
    private void avisar(String comando) {

        EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {

                ActionEvent evento = new ActionEvent(GestorCronometros.this, ActionEvent.ACTION_PERFORMED, comando);

                controlador.actionPerformed(evento);
            }
        });
    }

    /**
     * Inicia o reanuda el tiempo del workout.
     */
    public synchronized void iniciarWorkout() {
        workoutActivo = true;
    }

    /**
     * Inicia o reanuda el tiempo del ejercicio.
     */
    public synchronized void iniciarEjercicio() {
        ejercicioActivo = true;
    }

    /**
     * Inicia la cuenta atras de una serie.
     *
     * @param tiempo duracion en segundos
     */
    public synchronized void iniciarSerie(int tiempo) {

        serieActiva = false;
        segundosSerie = tiempo;

        avisar("ACTUALIZAR_SERIE");

        if (segundosSerie <= 0) {
            avisar("FIN_SERIE");
        } else {
            serieActiva = true;
        }
    }

    /**
     * Inicia la cuenta atras del descanso.
     *
     * @param tiempo duracion en segundos
     */
    public synchronized void iniciarDescanso(int tiempo) {

        descansoActivo = false;
        segundosDescanso = tiempo;

        avisar("ACTUALIZAR_DESCANSO");

        if (segundosDescanso <= 0) {
            avisar("FIN_DESCANSO");
        } else {
            descansoActivo = true;
        }
    }

    /**
     * Inicia la cuenta atras de preparacion.
     *
     * @param tiempo duracion en segundos
     */
    public synchronized void iniciarPreparacion(int tiempo) {

        preparacionActiva = false;
        segundosPreparacion = tiempo;

        avisar("ACTUALIZAR_PREPARACION");

        if (segundosPreparacion <= 0) {
            avisar("FIN_PREPARACION");
        } else {
            preparacionActiva = true;
        }
    }

    /**
     * Pausa el tiempo del workout.
     */
    public synchronized void pausarWorkout() {
        workoutActivo = false;
    }

    /**
     * Pausa el tiempo del ejercicio.
     */
    public synchronized void pausarEjercicio() {
        ejercicioActivo = false;
    }

    /**
     * Pausa el tiempo de la serie.
     */
    public synchronized void pausarSerie() {
        serieActiva = false;
    }

    /**
     * Pausa el tiempo del descanso.
     */
    public synchronized void pausarDescanso() {
        descansoActivo = false;
    }

    /**
     * Pausa el tiempo de preparacion.
     */
    public synchronized void pausarPreparacion() {
        preparacionActiva = false;
    }

    /**
     * Pausa todos los cronometros.
     */
    public synchronized void pausarTodos() {

        pausarWorkout();
        pausarEjercicio();
        pausarSerie();
        pausarDescanso();
        pausarPreparacion();
    }

    /**
     * Reanuda el tiempo del workout.
     */
    public synchronized void reanudarWorkout() {
        workoutActivo = true;
    }

    /**
     * Reanuda el tiempo del ejercicio.
     */
    public synchronized void reanudarEjercicio() {
        ejercicioActivo = true;
    }

    /**
     * Reanuda la cuenta atras de la serie.
     */
    public synchronized void reanudarSerie() {

        if (segundosSerie > 0) {
            serieActiva = true;
        }
    }

    /**
     * Reanuda la cuenta atras del descanso.
     */
    public synchronized void reanudarDescanso() {

        if (segundosDescanso > 0) {
            descansoActivo = true;
        }
    }

    /**
     * Reanuda la cuenta atras de preparacion.
     */
    public synchronized void reanudarPreparacion() {

        if (segundosPreparacion > 0) {
            preparacionActiva = true;
        }
    }

    /**
     * Reinicia los tiempos del ejercicio actual.
     */
    public synchronized void reiniciarEjercicio() {

        pausarEjercicio();
        pausarSerie();
        pausarDescanso();
        pausarPreparacion();

        segundosEjercicio = 0;
        segundosSerie = 0;
        segundosDescanso = 0;
        segundosPreparacion = 0;
    }

    /**
     * Reinicia todos los tiempos del workout.
     */
    public synchronized void reiniciarWorkout() {

        pausarTodos();

        segundosWorkout = 0;

        reiniciarEjercicio();
    }

    /**
     * Detiene el hilo del gestor.
     */
    public void detener() {

        ejecutando = false;
        hilo.interrupt();
    }

    /**
     * Devuelve el tiempo total del workout.
     */
    public synchronized int getSegundosWorkout() {
        return segundosWorkout;
    }

    /**
     * Devuelve el tiempo del ejercicio.
     */
    public synchronized int getSegundosEjercicio() {
        return segundosEjercicio;
    }

    /**
     * Devuelve el tiempo restante de la serie.
     */
    public synchronized int getSegundosSerie() {
        return segundosSerie;
    }

    /**
     * Devuelve el tiempo restante del descanso.
     */
    public synchronized int getSegundosDescanso() {
        return segundosDescanso;
    }

    /**
     * Devuelve el tiempo restante de preparacion.
     */
    public synchronized int getSegundosPreparacion() {
        return segundosPreparacion;
    }
}
