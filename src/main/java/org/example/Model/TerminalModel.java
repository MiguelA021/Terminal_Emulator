package org.example.Model;

public class TerminalModel {

    private ScreenBuffer screenBuffer;
    private ScrollbackBuffer scrollbackBuffer;
    private CursorState cursor;

    public TerminalModel(int cols, int rows) {
        screenBuffer = new ScreenBuffer(cols, rows);
        scrollbackBuffer = new ScrollbackBuffer(1000);
        cursor = CursorState.getInstance();

    }

    public void writeChar(char ch) {

        if (ch == '\n') {
            newLine();
            return;
        }

        if (cursor.getCol() >= screenBuffer.cols) {
            newLine();
        }

        if (cursor.getRow() >= screenBuffer.rows) {
            cursor.setRow(screenBuffer.rows-1);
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

    public void backspace() {

        if (cursor.getCol() > 0) {

            cursor.setCol(cursor.getCol() - 1);

            screenBuffer.setCell(
                    cursor.getCol(),
                    cursor.getRow(),
                    new TerminalCell(' ')
            );
        }
    }
}
