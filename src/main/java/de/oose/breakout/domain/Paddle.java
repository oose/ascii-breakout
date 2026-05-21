package de.oose.breakout.domain;

/**
 * The player-controlled paddle that deflects the ball upward.
 */
public class Paddle {

    private int x;
    private final int y;
    private final int width;
    private int velocityX;

    /**
     * Creates a paddle with its left edge at ({@code x}, {@code y}) and the given width.
     *
     * @param x     left-edge column (board coordinates)
     * @param y     row (board coordinates, fixed for the paddle's lifetime)
     * @param width number of columns the paddle occupies
     */
    public Paddle(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    /** Returns the column of the paddle's left edge. */
    public int getX() { return x; }

    /** Returns the row the paddle occupies. */
    public int getY() { return y; }

    /** Returns the width of the paddle in columns. */
    public int getWidth() { return width; }

    /** Returns the column of the paddle's right edge (inclusive). */
    public int getRightEdge() { return x + width - 1; }

    /**
     * Returns the horizontal velocity accumulated since the last
     * {@link #resetVelocity()} call, used to add spin to the ball on impact.
     */
    public int getVelocityX() { return velocityX; }

    /**
     * Moves the paddle one column to the left if not already at the left wall.
     *
     * @param boardWidth total board width in columns (used to enforce the boundary)
     */
    public void moveLeft(int boardWidth) {
        if (x > 1) { x--; velocityX--; }
    }

    /**
     * Moves the paddle one column to the right if not already at the right wall.
     *
     * @param boardWidth total board width in columns (used to enforce the boundary)
     */
    public void moveRight(int boardWidth) {
        if (getRightEdge() < boardWidth - 2) { x++; velocityX++; }
    }

    /** Resets the accumulated horizontal velocity to zero at the end of each tick. */
    public void resetVelocity() { velocityX = 0; }
}
