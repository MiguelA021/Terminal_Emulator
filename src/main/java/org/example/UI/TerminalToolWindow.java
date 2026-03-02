package org.example.UI;

import org.example.Session.TerminalSession;

import javax.swing.*;

public class TerminalToolWindow {

    public TerminalTabbedPane tabbedPane;

    public TerminalToolWindow() {
        tabbedPane = new TerminalTabbedPane();
    }

    public void createNewSession(TerminalSession session) {
        tabbedPane.addSession(session);
    }

    public void closeSession(int index) {
        tabbedPane.removeSession(index);
    }
}