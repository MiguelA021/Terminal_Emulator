package org.example.Session;

import org.example.Controller.TerminalController;
import org.example.Model.TerminalModel;
import org.example.Process.ProcessConnector;
import org.example.UI.TerminalPanel;
import org.example.UI.TerminalTheme;

import javax.swing.*;

public class TerminalSession {

    private TerminalModel model;
    private TerminalPanel view;
    private TerminalController controller;
    private ProcessConnector process;

    public TerminalSession() {

        model = new TerminalModel(100, 24);
        process = new ProcessConnector();
        controller = new TerminalController(model, null, process);

        view = new TerminalPanel(model, new TerminalTheme(), controller);

        controller.setView(view);

        process.setListener(controller::onProcessOutput);
    }

    public void start() {
        process.start(".");
    }

    public void stop() {
        process.destroy();
    }

    public JComponent getComponent() {
        return view;
    }
}