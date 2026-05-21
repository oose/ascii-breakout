package de.oose.breakout.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the mutable state of the play field: board dimensions, the ball, the paddle,
 * and the brick layout.
 *
 * <p>Coordinate system: origin (0,0) is the top-left corner; x increases right,
 * y increases downward.
 */
public class GameBoard {

    /** Default board width in columns, including side borders. */
    public static final int DEFAULT_WIDTH  = 42;

    /** Default board height in rows, including the bottom border. */
    public static final int DEFAULT_HEIGHT = 24;

    /** Number of brick rows in a standard level. */
    public static final int BRICK_ROWS     = 5;

    private final int width;
    private final int height;
    private Ball ball;
    private Paddle paddle;
    private List<Brick> bricks;

    /**
     * Creates an empty board with the given dimensions.
     *
     * @param width  total columns (includes border)
     * @param height total rows (includes border)
     */
    public GameBoard(int width, int height) {
        this.width = width;
        this.height = height;
        this.bricks = new ArrayList<>();
    }

    /** Returns the total width of the board in columns. */
    public int getWidth() { return width; }

    /** Returns the total height of the board in rows. */
    public int getHeight() { return height; }

    /** Returns the ball on this board. */
    public Ball getBall() { return ball; }

    /** Returns the paddle on this board. */
    public Paddle getPaddle() { return paddle; }

    /** Returns all bricks, including destroyed ones. */
    public List<Brick> getBricks() { return bricks; }

    /** Returns only the bricks that have not yet been destroyed. */
    public List<Brick> getActiveBricks() {
        return bricks.stream().filter(b -> !b.isDestroyed()).toList();
    }

    /** Replaces the ball on this board. */
    public void setBall(Ball ball) { this.ball = ball; }

    /** Replaces the paddle on this board. */
    public void setPaddle(Paddle paddle) { this.paddle = paddle; }

    /** Replaces the full brick list for this board. */
    public void setBricks(List<Brick> bricks) { this.bricks = bricks; }

    /**
     * Creates a fully populated board with default dimensions, a centered paddle,
     * a ball positioned just above the paddle, and five rows of colour-coded bricks.
     *
     * @return a new board ready for the first game tick
     */
    public static GameBoard createDefault() {
        GameBoard board = new GameBoard(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        board.setPaddle(new Paddle(17, 21, 8));
        board.setBall(new Ball(new Position(21, 20), new Velocity(1, -1)));

        BrickColor[] colors = { BrickColor.YELLOW, BrickColor.GREEN, BrickColor.BLUE, BrickColor.RED, BrickColor.GOLD };
        int brickWidth = (DEFAULT_WIDTH - 2) / 10;
        List<Brick> bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < 10; col++) {
                bricks.add(new Brick(1 + col * brickWidth, 2 + row, brickWidth, colors[row]));
            }
        }
        board.setBricks(bricks);
        return board;
    }
}
