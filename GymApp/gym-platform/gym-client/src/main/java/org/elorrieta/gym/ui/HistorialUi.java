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
package org.elorrieta.gym.ui;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import org.elorrieta.gym.ui.renderers.ModeloNoEditable;
import org.elorrieta.gym.ui.theme.UiFonts;

public class HistorialUi extends JPanel {

    private static final long serialVersionUID = 1L;
    private JButton btnRegresar;
    private JTable tabla;

    /**
     * Create the panel.
     */
    public HistorialUi() {
        setLayout(new GridBagLayout());

        // BOTON REGRESAR
        GridBagConstraints gbcBtnRegresar = new GridBagConstraints();
        gbcBtnRegresar.insets = new Insets(8, 10, 8, 10);
        gbcBtnRegresar.fill = GridBagConstraints.HORIZONTAL;
        gbcBtnRegresar.gridx = 0;
        gbcBtnRegresar.gridy = 0;

        btnRegresar = new JButton("Atrás");
        add(btnRegresar, gbcBtnRegresar);

        // TITULO
        GridBagConstraints gbcTitulo = new GridBagConstraints();
        gbcTitulo.insets = new Insets(8, 10, 16, 10);
        gbcTitulo.fill = GridBagConstraints.HORIZONTAL;
        gbcTitulo.gridx = 3;
        gbcTitulo.gridy = 1;
        gbcTitulo.gridwidth = 2;
        gbcTitulo.anchor = GridBagConstraints.CENTER;

        JLabel lblTitulo = new JLabel("HISTORIAL", JLabel.CENTER);
        lblTitulo.setFont(UiFonts.TITLE);
        add(lblTitulo, gbcTitulo);

        tabla = new JTable(new ModeloNoEditable(new String[] {}));

        JScrollPane scrollPane = new JScrollPane(tabla);
        GridBagConstraints gbc_scroll = new GridBagConstraints();
        gbc_scroll.insets = new Insets(8, 20, 20, 20);
        gbc_scroll.fill = GridBagConstraints.BOTH;
        gbc_scroll.gridx = 0;
        gbc_scroll.gridy = 2;
        gbc_scroll.gridwidth = 5;
        gbc_scroll.weightx = 1.0;
        gbc_scroll.weighty = 1.0;
        add(scrollPane, gbc_scroll);
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }

    public JTable getTabla() {
        return tabla;
    }

    public void cargarDatos(String[] columnas, List<String[]> filas) {
        ModeloNoEditable model = (ModeloNoEditable) tabla.getModel();
        model.setColumnIdentifiers(columnas);
        model.setRowCount(0);
        for (Object[] fila : filas) {
            model.addRow(fila);
        }
    }
}
