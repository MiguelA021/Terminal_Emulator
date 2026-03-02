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
    private InputHandler inputHandler;

    public TerminalController(TerminalModel model, TerminalPanel view, ProcessConnector process) {
        this.model = model;
        this.view = view;
        this.process = process;
        this.ansiParser = new AnsiParser(model);
        this.inputHandler = new InputHandler(process);


    }

    public void onProcessOutput(char ch) {
        ansiParser.parse(ch);

        javax.swing.SwingUtilities.invokeLater(() -> {
            view.repaint();
        });
    }

    public void sendCharacter(char ch) {
        process.write(String.valueOf(ch));
    }

    public void setView(TerminalPanel view) {
        this.view = view;
    }
}