package org.example.Controller;

import org.example.Model.TerminalModel;
import org.example.Process.ProcessConnector;
import org.example.UI.TerminalPanel;

import java.awt.event.KeyEvent;

public class TerminalController {

    private TerminalModel model;
    private TerminalPanel view;
    private ProcessConnector process;
    private AnsiParser ansiParser;

    public TerminalController(TerminalModel model, TerminalPanel view, ProcessConnector process) {
        this.model = model;
        this.view = view;
        this.process = process;
        this.ansiParser = new AnsiParser(model);

    }

    public void onProcessOutput(char ch) {
        ansiParser.parse(ch);

        javax.swing.SwingUtilities.invokeLater(() -> {
            view.repaint();
        });
    }

    public void sendCharacter(char ch) {
        if (ch == '\b') {

            model.backspace();

            javax.swing.SwingUtilities.invokeLater(() -> {
                view.repaint();
            });

            // Enviar DEL (127) en vez de \b
            process.write(String.valueOf((char) 127));

            return;
        }

        if (ch == '\n') {

            model.newLine();

            javax.swing.SwingUtilities.invokeLater(() -> {
                view.repaint();
            });

            process.write(System.lineSeparator());
            return;
        }

        model.writeChar(ch);

        javax.swing.SwingUtilities.invokeLater(() -> {
            view.repaint();
        });

        process.write(String.valueOf(ch));
    }

    public void setView(TerminalPanel view) {
        this.view = view;
    }
}