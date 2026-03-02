package org.example.UI;

import org.example.Session.TerminalSession;

import javax.swing.*;

public class TerminalTabbedPane extends JTabbedPane {

    public void addSession(TerminalSession session) {
        addTab("Session", session.getComponent());
    }

    public void removeSession(int index) {
        removeTabAt(index);
    }
}