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
package org.elorrieta.gym.ui.renderers;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import org.elorrieta.gym.ui.EjercicioCardUi;
import org.elorrieta.gymcommon.modelo.Ejercicio;

/**
 * Permite mostrar cada ejercicio de una lista como una tarjeta.
 * Cambia el color de la tarjeta cuando esta seleccionada.
 */
public class EjercicioCardRenderer implements ListCellRenderer<Ejercicio> {

    /**
     * Crea una tarjeta para mostrar un ejercicio en la lista.
     *
     * @param list lista de ejercicios
     * @param value ejercicio que se va a mostrar
     * @param index posicion del ejercicio en la lista
     * @param isSelected indica si el ejercicio esta seleccionado
     * @param cellHasFocus indica si la celda tiene el foco
     * @return tarjeta con los datos del ejercicio
     */
    @Override
    public Component getListCellRendererComponent(
            JList<? extends Ejercicio> list, Ejercicio value, int index, boolean isSelected, boolean cellHasFocus) {

        EjercicioCardUi card = new EjercicioCardUi();
        card.mostrarEjercicio(value, index + 1);

        if (isSelected) {
            card.setBackground(new Color(15, 100, 154));
        } else {
            card.setBackground(new Color(12, 48, 78));
        }

        return card;
    }
}
