package org.example.Model;

public class ScreenBuffer {

    private TerminalCell[][] cells;
    private int rows;
    private int cols;

    public ScreenBuffer(int cols, int rows) {
        this.rows = rows;
        this.cols = cols;
        cells = new TerminalCell[rows][cols];
        clear();
    }

    public TerminalCell getCell(int col, int row) {
        return cells[row][col];
    }

    public void setCell(int col, int row, TerminalCell cell) {
        cells[row][col] = cell;
    }

    public void clear() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new TerminalCell(' ');
            }
        }
    }

    public TerminalLine getLine(int index) {
        TerminalLine line = new TerminalLine();
        for (int c = 0; c < cols; c++) {
            line.addCell(cells[index][c]);
        }
        return line;
    }
}
