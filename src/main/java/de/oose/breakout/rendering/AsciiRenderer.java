package de.oose.breakout.rendering;

import de.oose.breakout.domain.*;

import java.io.PrintStream;
import java.util.Arrays;

/**
 * Renders the game as ASCII art to a {@link PrintStream}.
 *
 * <p>Layout conventions:
 * <ul>
 *   <li>HUD line above the top border: {@code Score: 240  Lives: 3  Level: 1}</li>
 *   <li>Border: {@code +} corners, {@code -} top/bottom, {@code |} sides</li>
 *   <li>Ball: {@code O}; Paddle: {@code =} repeated; Brick: first char of color name</li>
 * </ul>
 */
public class AsciiRenderer implements Renderer {

    private final PrintStream out;

    /**
     * Creates a renderer that writes to the given stream.
     *
     * @param out destination stream (typically {@code System.out})
     */
    public AsciiRenderer(PrintStream out) {
        this.out = out;
    }

    /**
     * Renders a single frame by delegating to {@link #renderToString} and writing
     * the result to the configured {@link PrintStream}.
     *
     * @param board the play field to render
     * @param state the HUD data (score, lives, level) to render
     */
    @Override
    public void render(GameBoard board, GameState state) {
        out.print(renderToString(board, state));
    }

    /**
     * Builds and returns the full frame as a single string. Useful in tests for
     * asserting rendered output without capturing {@code System.out}.
     *
     * @param board the play field to render
     * @param state the HUD data (score, lives, level) to render
     * @return the rendered frame including the HUD line and trailing newline
     */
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
