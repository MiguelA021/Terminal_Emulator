package org.example.Model;

import java.awt.Color;

public class TerminalCell {

    private char character;
    private Color foreground = Color.WHITE;
    private Color background = Color.BLACK;
    private boolean bold = false;

    public TerminalCell(char character) {
        this.character = character;
    }

    public char getCharacter() { return character; }
    public Color getForeground() { return foreground; }
    public Color getBackground() { return background; }
    public boolean isBold() { return bold; }
}