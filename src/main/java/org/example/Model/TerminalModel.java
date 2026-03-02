package org.example.Model;

public class TerminalModel {

    private ScreenBuffer screenBuffer;
    private ScrollbackBuffer scrollbackBuffer;
    private CursorState cursor;

    public TerminalModel(int cols, int rows) {
        screenBuffer = new ScreenBuffer(cols, rows);
        scrollbackBuffer = new ScrollbackBuffer(1000);
        cursor = new CursorState();

    }

    public void writeChar(char ch) {
        System.out.println("RECIBIDO: " + ch);

        if (ch == '\n') {
            newLine();
            return;
        }

        if (cursor.getCol() >= 80) {
            newLine();
        }

        if (cursor.getRow() >= 24) {
            cursor.setRow(23);
        }

        screenBuffer.setCell(cursor.getCol(), cursor.getRow(),
                new TerminalCell(ch));

        cursor.incrementCol();
    }


    public void newLine() {
        cursor.setCol(0);
        cursor.incrementRow();
    }

    public void scroll() {
        scrollbackBuffer.addLine(screenBuffer.getLine(0));
    }

    public void resize(int cols, int rows) {
        screenBuffer = new ScreenBuffer(cols, rows);
    }

    public TerminalCell getCell(int r, int c) {
        return screenBuffer.getCell(c, r);
    }
}
