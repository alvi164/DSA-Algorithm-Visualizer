package org.example;

import javax.swing.*;

public class Launch {
    public static void main(String[] args) {
        AppTheme.installLookAndFeel();
        SwingUtilities.invokeLater(() -> {
            MainApp app = new MainApp();
            app.setVisible(true);
        });
    }
}
