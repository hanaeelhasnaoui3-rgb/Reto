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
import java.util.ArrayList;
import java.util.List;
import org.elorrieta.gym.model.ConexionServidor;
import org.elorrieta.gym.model.Respuesta;
import org.elorrieta.gym.model.SesionUsuario;
import org.elorrieta.gym.ui.HistorialUi;
import org.elorrieta.gym.utils.CalculadoraHistorial;
import org.elorrieta.gym.utils.UiUtils;
import org.elorrieta.gym.utils.enums.Accion;
import org.elorrieta.gymcommon.modelo.HistorialDTO;
import org.elorrieta.gymcommon.modelo.Usuario;

/**
 * Controlador de la pantalla de historial.
 * Permite cargar y mostrar los workouts realizados por el usuario.
 */
public class HistorialUiController extends BaseController implements ActionListener, IControladorActivable {

    private HistorialUi ventana;
    private final ConexionServidor conexion = new ConexionServidor();

    /**
     * Crea el controlador y configura el boton para regresar.
     *
     * @param manager gestor de las pantallas
     * @param ventana pantalla de historial
     */
    public HistorialUiController(PanelManager manager, HistorialUi ventana) {
        super(manager);
        this.ventana = ventana;
        addListeners(ventana.getBtnRegresar(), Accion.REGRESAR);
    }

    /**
     * Carga el historial cuando se muestra la pantalla.
     */
    @Override
    public void onMostrar() {
        obtenerHistorial();
    }

    /**
     * Ejecuta la accion seleccionada por el usuario.
     *
     * @param comando accion que se quiere ejecutar
     */
    @Override
    protected void ejecutar(Accion comando) {
        if (comando == Accion.REGRESAR) {
            manager.regresar();
        }
    }

    /**
     * Pide al servidor el historial del usuario conectado.
     * Si ocurre un error, muestra un mensaje en la pantalla.
     */
    public void obtenerHistorial() {
        Usuario usuario = SesionUsuario.getInstancia().getUsuario();

        if (usuario == null) {
            UiUtils.mostrarError(ventana, "No hay usuario conectado.");
        } else {
            Respuesta respuesta = conexion.getHistorial(usuario);

            if (respuesta.isOk()) {
                loadHistory(respuesta);
            } else {
                UiUtils.mostrarError(ventana, respuesta.getError());
            }
        }
    }

    /**
     * Prepara los datos del historial y los muestra en una tabla.
     * Utiliza CalculadoraHistorial para formatear tiempos y fechas.
     *
     * @param respuesta respuesta del servidor con el historial
     */
    private void loadHistory(Respuesta respuesta) {
        String[] columnas = {"Nombre workout", "Nivel", "Tiempo total", "Tiempo previsto", "Fecha", "% completado"};

        List<String[]> filas = new ArrayList<>();
        List<HistorialDTO> historial = respuesta.getHistorial();

        for (HistorialDTO dto : historial) {
            String[] fila = {
                dto.getNombreWorkout(),
                String.valueOf(dto.getNivel()),
                CalculadoraHistorial.formatearTiempo(dto.getTiempoReal()),
                CalculadoraHistorial.formatearTiempo(dto.getTiempoPrevisto()),
                CalculadoraHistorial.formatearFecha(dto.getFecha()),
                dto.calcularPorcentaje() + "%"
            };

            filas.add(fila);
        }

        ventana.cargarDatos(columnas, filas);
    }
}
