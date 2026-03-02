package org.example;

/**
 * Hello world!
 *
 */
import org.example.Session.TerminalSession;
import org.example.UI.TerminalToolWindow;

import javax.swing.*;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Crear ventana principal
            JFrame frame = new JFrame("Terminal IDE");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 500);
            frame.setLocationRelativeTo(null);

            // Crear herramienta principal
            TerminalToolWindow toolWindow = new TerminalToolWindow();

            // Crear sesión
            TerminalSession session = new TerminalSession();
            session.start();

            // Agregar sesión al tabbed pane
            toolWindow.createNewSession(session);

            // Agregar al frame
            frame.setContentPane(toolWindow.tabbedPane);
            frame.setVisible(true);

        });
    }
}