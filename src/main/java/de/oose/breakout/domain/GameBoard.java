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
        return bricks.stream().filter(b -> !b.isDestroyed()).toList();
    }

    public void setBall(Ball ball) { this.ball = ball; }
    public void setPaddle(Paddle paddle) { this.paddle = paddle; }
    public void setBricks(List<Brick> bricks) { this.bricks = bricks; }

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
