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
import org.elorrieta.gym.ui.WorkoutCardUi;
import org.elorrieta.gymcommon.modelo.Workout;

/**
 * Permite mostrar cada workout de una lista como una tarjeta.
 * Cambia el color de la tarjeta cuando esta seleccionada.
 */
public class WorkoutCardRenderer implements ListCellRenderer<Workout> {

    /**
     * Crea una tarjeta para mostrar un workout en la lista.
     *
     * @param list lista de workouts
     * @param value workout que se va a mostrar
     * @param index posicion del workout en la lista
     * @param isSelected indica si el workout esta seleccionado
     * @param cellHasFocus indica si la celda tiene el foco
     * @return tarjeta con los datos del workout
     */
    @Override
    public Component getListCellRendererComponent(
            JList<? extends Workout> list, Workout value, int index, boolean isSelected, boolean cellHasFocus) {

        WorkoutCardUi card = new WorkoutCardUi();
        card.mostrarWorkout(value);

        if (isSelected) {
            card.setBackground(new Color(15, 100, 154));
        } else {
            card.setBackground(new Color(12, 48, 78));
        }

        return card;
    }
}
