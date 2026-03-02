package org.example.Model;

import java.util.ArrayList;
import java.util.List;

public class TerminalLine {

    private List<TerminalCell> cells = new ArrayList<>();

    public void addCell(TerminalCell cell) {
        cells.add(cell);
    }

    public List<TerminalCell> getCells() {
        return cells;
    }
}
