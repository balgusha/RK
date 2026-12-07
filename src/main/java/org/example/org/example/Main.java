package org.example;

import org.example.database.DatabaseConnection;
import org.example.gui.Dashboard;

import javax.swing.*;

/**
 * Unified launcher for both stages of the Hotel Management System.
 * No arguments: launch the PostgreSQL/Swing application (stage 2).
 * Argument "legacy": launch the original console application (stage 1).
 */
public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && "legacy".equalsIgnoreCase(args[0])) {
            app.Main.main(new String[0]);
            return;
        }

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                DatabaseConnection.initializeExtraTables();
                new Dashboard().setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Қосымшаны іске қосу қатесі: " + e.getMessage(),
                        "Database error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
