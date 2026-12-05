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

import java.awt.Component;
import javax.swing.JOptionPane;
import org.elorrieta.gym.utils.enums.Mensajes;

/**
 * Utilidades para mostrar diálogos de Swing. Cada método admite un
 * {@code String} o un {@link Mensajes}.
 */
public final class UiUtils {

    private static final String TITULO_ERROR = "Error";
    private static final String TITULO_INFO = "Información";
    private static final String TITULO_WARNING = "Advertencia";

    private UiUtils() {}

    /** Muestra un diálogo de error. */
    public static void mostrarError(Component parent, String mensaje) {
        mostrar(parent, mensaje, TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
    }

    /** Muestra un diálogo de error con un mensaje predefinido. */
    public static void mostrarError(Component parent, Mensajes mensaje) {
        mostrarError(parent, mensaje.getMsg());
    }

    /** Muestra un diálogo informativo. */
    public static void mostrarInfo(Component parent, String mensaje) {
        mostrar(parent, mensaje, TITULO_INFO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** Muestra un diálogo informativo con un mensaje predefinido. */
    public static void mostrarInfo(Component parent, Mensajes mensaje) {
        mostrarInfo(parent, mensaje.getMsg());
    }

    /** Muestra un diálogo de advertencia. */
    public static void mostrarWarning(Component parent, String mensaje) {
        mostrar(parent, mensaje, TITULO_WARNING, JOptionPane.WARNING_MESSAGE);
    }

    /** Muestra un diálogo de advertencia con un mensaje predefinido. */
    public static void mostrarWarning(Component parent, Mensajes mensaje) {
        mostrarWarning(parent, mensaje.getMsg());
    }

    /**
     * Muestra un diálogo de confirmación Sí/No.
     *
     * @return {@code true} si el usuario pulsa "Sí".
     */
    public static boolean confirmar(Component parent, String mensaje, String titulo) {
        int opcion = JOptionPane.showConfirmDialog(
                parent, mensaje, titulo, JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        return opcion == JOptionPane.YES_OPTION;
    }

    /**
     * Muestra un diálogo de confirmación Sí/No con un mensaje predefinido.
     *
     * @return {@code true} si el usuario pulsa "Sí".
     */
    public static boolean confirmar(Component parent, Mensajes mensaje, String titulo) {
        return confirmar(parent, mensaje.getMsg(), titulo);
    }

    private static void mostrar(Component parent, String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(parent, mensaje, titulo, tipo);
    }
}
