package org.example.Controller;

import org.example.Process.ProcessConnector;

import java.awt.event.KeyEvent;

public class InputHandler {

    private ProcessConnector process;

    public InputHandler(ProcessConnector process) {
        this.process = process;
    }

    public void handleKey(KeyEvent event) {
        char ch = event.getKeyChar();
        sendToProcess(String.valueOf(ch));
    }

    public void sendToProcess(String text) {
        process.write(text);
    }
}