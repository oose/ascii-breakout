package de.oose.breakout.domain;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    public static final int DEFAULT_WIDTH  = 42;
    public static final int DEFAULT_HEIGHT = 24;
    public static final int BRICK_ROWS     = 5;

    private final int width;
    private final int height;
    private Ball ball;
    private Paddle paddle;
    private List<Brick> bricks;

    public GameBoard(int width, int height) {
        this.width = width;
        this.height = height;
        this.bricks = new ArrayList<>();
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Ball getBall() { return ball; }
    public Paddle getPaddle() { return paddle; }
    public List<Brick> getBricks() { return bricks; }

    public List<Brick> getActiveBricks() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void setBall(Ball ball) { this.ball = ball; }
    public void setPaddle(Paddle paddle) { this.paddle = paddle; }
    public void setBricks(List<Brick> bricks) { this.bricks = bricks; }

    public static GameBoard createDefault() {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
