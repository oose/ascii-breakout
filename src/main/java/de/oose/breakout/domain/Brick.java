package de.oose.breakout.domain;

public class Brick {

    private final int x;
    private final int y;
    private final int width;
    private final BrickColor color;
    private boolean destroyed;

    public Brick(int x, int y, int width, BrickColor color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.color = color;
        this.destroyed = false;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public BrickColor getColor() { return color; }
    public boolean isDestroyed() { return destroyed; }

    public void destroy() { throw new UnsupportedOperationException("not implemented yet"); }

    public int getPoints() { throw new UnsupportedOperationException("not implemented yet"); }
}
