package de.oose.breakout.domain;

public class Paddle {

    private int x;
    private final int y;
    private final int width;
    private int velocityX;

    public Paddle(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getRightEdge() { return x + width - 1; }
    public int getVelocityX() { return velocityX; }

    public void moveLeft(int boardWidth) {
        if (x > 1) { x--; velocityX--; }
    }

    public void moveRight(int boardWidth) {
        if (getRightEdge() < boardWidth - 2) { x++; velocityX++; }
    }

    public void resetVelocity() { velocityX = 0; }
}
