package org.example.Controller;

import org.example.Model.TerminalModel;
import org.example.ParserState;

public class AnsiParser {

    private ParserState state = ParserState.TEXT;
    private TerminalModel model;

    public AnsiParser(TerminalModel model) {
        this.model = model;
    }

    public void parse(char ch) {
        switch (state) {
            case TEXT:
                if (ch == 27) { // ESC
                    state = ParserState.ESC;
                } else {
                    model.writeChar(ch);
                }
                break;

            case ESC:
                if (ch == '[') {
                    state = ParserState.CSI;
                } else {
                    state = ParserState.TEXT;
                }
                break;

            case CSI:
                // Simplificado
                state = ParserState.TEXT;
                break;
        }
    }

    public void reset() {
        state = ParserState.TEXT;
    }
}