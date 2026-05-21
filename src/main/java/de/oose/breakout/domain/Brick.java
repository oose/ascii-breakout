package de.oose.breakout.domain;

/**
 * A single brick on the board. Bricks are destroyed on ball impact and award
 * points based on their {@link BrickColor}.
 */
public class Brick {

    private final int x;
    private final int y;
    private final int width;
    private final BrickColor color;
    private boolean destroyed;

    /**
     * Creates an intact brick at ({@code x}, {@code y}) with the given dimensions and color.
     *
     * @param x     left-edge column (board coordinates)
     * @param y     row (board coordinates)
     * @param width number of columns the brick occupies
     * @param color color tier, which determines point value and render character
     */
    public Brick(int x, int y, int width, BrickColor color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.color = color;
        this.destroyed = false;
    }

    /** Returns the column of the brick's left edge. */
    public int getX() { return x; }

    /** Returns the row the brick occupies. */
    public int getY() { return y; }

    /** Returns the width of the brick in columns. */
    public int getWidth() { return width; }

    /** Returns the color tier of this brick. */
    public BrickColor getColor() { return color; }

    /** Returns {@code true} if this brick has been destroyed by the ball. */
    public boolean isDestroyed() { return destroyed; }

    /** Marks this brick as destroyed. */
    public void destroy() { destroyed = true; }

    /** Returns the score awarded when this brick is destroyed. */
    public int getPoints() { return color.getPoints(); }
}
