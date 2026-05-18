package de.oose.breakout.rendering;

import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;

import java.io.PrintStream;

public class AsciiRenderer implements Renderer {

    private final PrintStream out;

    public AsciiRenderer(PrintStream out) {
        this.out = out;
    }

    @Override
    public void render(GameBoard board, GameState state) {
        out.print(renderToString(board, state));
    }

    public String renderToString(GameBoard board, GameState state) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
