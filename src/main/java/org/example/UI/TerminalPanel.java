package org.example.UI;


import org.example.Controller.TerminalController;
import org.example.Model.CursorState;
import org.example.Model.TerminalModel;
import org.example.Model.TerminalCell;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TerminalPanel extends JPanel {

    private TerminalModel model;
    private TerminalTheme theme;
    private TerminalController controller;


    public TerminalPanel(TerminalModel model, TerminalTheme theme, TerminalController controller) {

        this.model = model;
        this.theme = theme;
        this.controller = controller;


        setBackground(theme.getBackgroundColor());
        setFocusable(true);

        setupKeyBindings();
    }

    private void setupKeyBindings() {

        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Captura TODAS las teclas imprimibles
        for (char c = 32; c < 127; c++) {

            String key = "char_" + c;
            inputMap.put(KeyStroke.getKeyStroke(c), key);

            char finalC = c;
            actionMap.put(key, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    controller.sendCharacter(finalC);
                }
            });
        }

        // ENTER
        inputMap.put(KeyStroke.getKeyStroke("ENTER"), "enter");
        actionMap.put("enter", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.sendCharacter('\n');
            }
        });

        // BACKSPACE
        inputMap.put(KeyStroke.getKeyStroke("BACK_SPACE"), "backspace");
        actionMap.put("backspace", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.sendCharacter('\b');
            }
        });

        //CLEAR
        inputMap.put(KeyStroke.getKeyStroke("<Ctrl>-l"), "clear");
        actionMap.put("clear", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
//TODO
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Monospaced", Font.PLAIN, 14));

        for (int r = 0; r < 24; r++) {
            for (int c = 0; c < 80; c++) {

                TerminalCell cell = model.getCell(r, c);

                if (cell != null) {
                    g.setColor(cell.getForeground());
                    g.drawString(String.valueOf(cell.getCharacter()), c * 10, (r + 1) * 15);
                }


            }
        }
        g.setColor(theme.getCursorColor());
        int x = CursorState.getInstance().getCol() * 10;  // depende del ancho de tu fuente
        int y = CursorState.getInstance().getRow() * 15;  // depende de la altura de la fuente
        g.fillRect(x , y + 1, 5, 15);  // subrayado del cursor

    }
}