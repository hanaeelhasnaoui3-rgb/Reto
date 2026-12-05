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
package org.elorrieta.gym;

import com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme;
import javax.swing.SwingUtilities;
import org.elorrieta.gym.controller.PanelManager;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatCobalt2IJTheme.setup();
            new PanelManager().iniciar();
        });
    }
}
