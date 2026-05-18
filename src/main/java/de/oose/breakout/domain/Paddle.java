package de.oose.breakout.domain;

public class Paddle {

    private int x;
    private final int y;
    private final int width;

    public Paddle(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getRightEdge() { throw new UnsupportedOperationException("not implemented yet"); }

    public void moveLeft(int boardWidth) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void moveRight(int boardWidth) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
