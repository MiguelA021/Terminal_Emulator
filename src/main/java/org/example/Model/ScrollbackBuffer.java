package org.example.Model;

import java.util.ArrayList;
import java.util.List;

public class ScrollbackBuffer {

    private List<TerminalLine> lines;
    private int maxSize;

    public ScrollbackBuffer(int maxSize) {
        this.maxSize = maxSize;
        this.lines = new ArrayList<>();
    }

    public void addLine(TerminalLine line) {
        if (lines.size() >= maxSize) {
            lines.remove(0);
        }
        lines.add(line);
    }

    public TerminalLine getLine(int index) {
        return lines.get(index);
    }
}