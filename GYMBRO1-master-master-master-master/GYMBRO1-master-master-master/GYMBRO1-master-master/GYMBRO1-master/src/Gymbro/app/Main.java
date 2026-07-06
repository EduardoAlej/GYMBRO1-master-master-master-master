package Gymbro.app;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new InterfazRolesApp();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Error al iniciar el sistema: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
