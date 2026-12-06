package App;

import App.controller.ApplicationController;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            error.printStackTrace();
            SwingUtilities.invokeLater(() -> {
                String message = error.getMessage();
                if (message == null || message.trim().isEmpty()) {
                    message = error.getClass().getSimpleName();
                }
                JOptionPane.showMessageDialog(
                        null,
                        "The app could not start:\n" + message,
                        "Startup Error",
                        JOptionPane.ERROR_MESSAGE);
            });
        });
        SwingUtilities.invokeLater(() -> {
            try {
                ApplicationController app = new ApplicationController();
                app.start();
            } catch (RuntimeException error) {
                Thread.getDefaultUncaughtExceptionHandler()
                        .uncaughtException(Thread.currentThread(), error);
            }
        });
    }
}
