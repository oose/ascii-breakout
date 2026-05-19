package de.oose.breakout.rendering;

import de.oose.breakout.domain.*;

import java.io.PrintStream;
import java.util.Arrays;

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
        int w = board.getWidth();
        int h = board.getHeight();
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("Score: %d  Lives: %d  Level: %d%n",
                state.getScore(), state.getLives(), state.getLevel()));

        char[][] grid = new char[h][w];
        for (char[] row : grid) Arrays.fill(row, ' ');

        for (int y = 0; y < h; y++) {
            grid[y][0] = '|';
            grid[y][w - 1] = '|';
        }

        for (Brick brick : board.getActiveBricks()) {
            char ch = brick.getColor().toChar();
            for (int i = 0; i < brick.getWidth(); i++) {
                grid[brick.getY()][brick.getX() + i] = ch;
            }
        }

        Paddle paddle = board.getPaddle();
        for (int i = 0; i < paddle.getWidth(); i++) {
            grid[paddle.getY()][paddle.getX() + i] = '=';
        }

        int bx = (int) board.getBall().getPosition().x();
        int by = (int) board.getBall().getPosition().y();
        grid[by][bx] = 'O';

        for (char[] row : grid) {
            sb.append(new String(row)).append('\n');
        }

        sb.append('+');
        for (int i = 0; i < w - 2; i++) sb.append('-');
        sb.append('+').append('\n');

        return sb.toString();
    }
}
