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

import java.awt.event.ActionListener;
import org.elorrieta.gym.ui.ResumenUi;
import org.elorrieta.gym.utils.CalculadoraEjercicio;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gym.utils.enums.Mensajes;
import org.elorrieta.gym.utils.enums.Pantalla;

/**
 * Controlador de la pantalla de resumen final del workout.
 */
public class ResumenUiController extends BaseController implements ActionListener {
    private ResumenUi ventana;

    public ResumenUiController(PanelManager manager, ResumenUi ventana) {
        super(manager);
        this.ventana = ventana;
        addListeners(ventana.getBtnAceptar(), Accion.CONFIRMAR);
    }

    /**
     * Muestra el resultado final del workout.
     *
     * @param realizados ejercicios terminados
     * @param total total de ejercicios
     * @param segundosTotales tiempo total en segundos
     */
    public void mostrarResumen(int realizados, int total, int segundosTotales) {
        int porcentaje = CalculadoraEjercicio.calcularPorcentaje(realizados, total);
        String tiempo = CalculadoraEjercicio.formatearTiempo(segundosTotales);
        String mensaje;

        if (porcentaje == 100) {
            mensaje = Mensajes.WORKOUT_COMPLETADO.getMsg();
        } else if (porcentaje >= 50) {
            mensaje = Mensajes.WORKOUT_CASI_COMPLETADO.getMsg();
        } else {
            mensaje = Mensajes.WORKOUT_SEGUIR_INTENTANDO.getMsg();
        }

        ventana.mostrarResumen(realizados, total, tiempo, porcentaje, mensaje);
    }

    @Override
    protected void ejecutar(Accion comando) {
        if (comando == Accion.CONFIRMAR) {
            manager.navegarA(Pantalla.WORKOUTS);
        }
    }
}
