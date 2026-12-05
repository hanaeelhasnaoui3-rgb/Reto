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

import javax.swing.table.DefaultTableModel;

/**
 * Modelo de tabla que no permite modificar las celdas.
 */
public class ModeloNoEditable extends DefaultTableModel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crea un modelo de tabla con las columnas indicadas y sin filas.
     *
     * @param columnas nombres de las columnas de la tabla
     */
    public ModeloNoEditable(String[] columnas) {
        super(columnas, 0);
    }

    /**
     * Indica que las celdas de la tabla no se pueden editar.
     *
     * @param row fila de la celda
     * @param column columna de la celda
     * @return false porque ninguna celda se puede editar
     */
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}
