package org.example.Model;

public class CursorState {

    private int row;
    private int col;
    private boolean visible = true;

    public int getRow() { return row; }
    public int getCol() { return col; }

    public void setRow(int row) { this.row = row; }
    public void setCol(int col) { this.col = col; }

    public void incrementRow() { row++; }
    public void incrementCol() { col++; }

    public boolean isVisible() { return visible; }
}
