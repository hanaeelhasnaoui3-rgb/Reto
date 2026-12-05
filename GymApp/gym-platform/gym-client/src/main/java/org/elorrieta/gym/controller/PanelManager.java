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

import java.awt.CardLayout;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import org.elorrieta.gym.ui.BienvenidaUi;
import org.elorrieta.gym.ui.EjercicioUi;
import org.elorrieta.gym.ui.HistorialUi;
import org.elorrieta.gym.ui.LoginUi;
import org.elorrieta.gym.ui.PerfilUi;
import org.elorrieta.gym.ui.RegistroUi;
import org.elorrieta.gym.ui.ResumenUi;
import org.elorrieta.gym.ui.WorkoutsUi;
import org.elorrieta.gym.utils.enums.Pantalla;

/**
 * Gestiona la ventana principal y la navegacion entre pantallas.
 * Guarda los paneles, sus controladores y el historial de navegacion.
 */
public class PanelManager {

    private final JFrame frame;
    private final CardLayout layout = new CardLayout();
    private final JPanel contenedor = new JPanel(layout);

    private final Map<Pantalla, JPanel> paneles = new EnumMap<>(Pantalla.class);
    private final Map<Pantalla, Object> controladores = new EnumMap<>(Pantalla.class);
    private final LinkedList<Pantalla> historial = new LinkedList<>();

    /**
     * Crea la ventana principal y prepara todas las pantallas.
     */
    public PanelManager() {
        frame = new JFrame("App");
        frame.setResizable(false);
        frame.setSize(1050, 700);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(contenedor);

        construir();
    }

    /**
     * Crea las pantallas y sus controladores.
     */
    private void construir() {

        BienvenidaUi pBienvenida = new BienvenidaUi();
        registrar(Pantalla.BIENVENIDA, pBienvenida, new BienvenidaUiController(this, pBienvenida));

        LoginUi pLogin = new LoginUi();
        registrar(Pantalla.LOGIN, pLogin, new LoginUiController(this, pLogin));

        HistorialUi pHistorial = new HistorialUi();
        registrar(Pantalla.HISTORIAL, pHistorial, new HistorialUiController(this, pHistorial));

        RegistroUi pRegistro = new RegistroUi();
        registrar(Pantalla.REGISTRO, pRegistro, new RegistroUiController(this, pRegistro));

        PerfilUi pPerfil = new PerfilUi();
        registrar(Pantalla.PERFIL, pPerfil, new PerfilUiController(this, pPerfil));

        ResumenUi pResumen = new ResumenUi();
        registrar(Pantalla.RESUMEN, pResumen, new ResumenUiController(this, pResumen));

        EjercicioUi pEjercicio = new EjercicioUi();
        EjercicioUiController cEjercicio = new EjercicioUiController(this, pEjercicio);
        registrar(Pantalla.EJERCICIO, pEjercicio, cEjercicio);

        WorkoutsUi pWorkouts = new WorkoutsUi();
        registrar(Pantalla.WORKOUTS, pWorkouts, new WorkoutsUiController(this, pWorkouts));
    }

    /**
     * Guarda una pantalla y su controlador.
     * Tambien añade el panel al contenedor principal.
     *
     * @param pantalla pantalla que se va a registrar
     * @param panel panel de la pantalla
     * @param controlador controlador de la pantalla
     */
    private void registrar(Pantalla pantalla, JPanel panel, Object controlador) {
        paneles.put(pantalla, panel);
        controladores.put(pantalla, controlador);
        contenedor.add(panel, pantalla.name());
    }

    /**
     * Inicia la aplicacion mostrando la pantalla de bienvenida.
     */
    public void iniciar() {
        historial.addLast(Pantalla.BIENVENIDA);
        activar(Pantalla.BIENVENIDA);
        mostrar(Pantalla.BIENVENIDA);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Cambia a otra pantalla y la guarda en el historial.
     *
     * @param destino pantalla a la que se quiere ir
     */
    public void navegarA(Pantalla destino) {
        if (destino != historial.peekLast()) {
            desactivar(historial.peekLast());
            activar(destino);
            historial.addLast(destino);
            mostrar(destino);
        }
    }

    /**
     * Cambia de pantalla y borra el historial anterior.
     *
     * @param destino pantalla a la que se quiere ir
     */
    public void navegarLimpiandoHistorial(Pantalla destino) {
        desactivar(historial.peekLast());
        historial.clear();
        historial.addLast(destino);
        activar(destino);
        mostrar(destino);
    }

    /**
     * Vuelve a la pantalla anterior si existe.
     */
    public void regresar() {
        if (historial.size() > 1) {
            desactivar(historial.removeLast());
            Pantalla destino = historial.getLast();
            activar(destino);
            mostrar(destino);
        }
    }

    /**
     * Muestra la pantalla indicada.
     *
     * @param pantalla pantalla que se quiere mostrar
     */
    private void mostrar(Pantalla pantalla) {
        layout.show(contenedor, pantalla.name());
    }

    /**
     * Llama a onMostrar si el controlador utiliza IControladorActivable.
     *
     * @param pantalla pantalla que se va a activar
     */
    private void activar(Pantalla pantalla) {
        if (controladores.get(pantalla) instanceof IControladorActivable activable) {
            activable.onMostrar();
        }
    }

    /**
     * Llama a onOcultar si el controlador utiliza IControladorActivable.
     *
     * @param pantalla pantalla que se va a desactivar
     */
    private void desactivar(Pantalla pantalla) {
        if (pantalla != null && controladores.get(pantalla) instanceof IControladorActivable activable) {
            activable.onOcultar();
        }
    }

    /**
     * Obtiene el controlador de una pantalla.
     *
     * @param pantalla pantalla del controlador
     * @return controlador de la pantalla
     */
    public Object getControlador(Pantalla pantalla) {
        return controladores.get(pantalla);
    }

    /**
     * Obtiene el controlador de una pantalla con el tipo indicado.
     *
     * @param <T> tipo del controlador
     * @param pantalla pantalla del controlador
     * @param tipo clase del controlador
     * @return controlador del tipo indicado
     * @throws ClassCastException si el controlador no es del tipo indicado
     */
    public <T> T getControlador(Pantalla pantalla, Class<T> tipo) {
        return tipo.cast(controladores.get(pantalla));
    }
}
