package de.oose.breakout.engine;

import de.oose.breakout.domain.Ball;
import de.oose.breakout.domain.Brick;
import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;
import de.oose.breakout.domain.Paddle;
import de.oose.breakout.domain.Position;
import de.oose.breakout.domain.Velocity;

public class GameEngine {

    private final GameBoard board;
    private final GameState state;
    private final CollisionDetector collisionDetector;

    public GameEngine(GameBoard board, GameState state,
                      CollisionDetector collisionDetector) {
        this.board = board;
        this.state = state;
        this.collisionDetector = collisionDetector;
    }

    public GameBoard getBoard() { return board; }
    public GameState getState() { return state; }

    public void tick() {
        if (state.getPhase() != GameState.Phase.PLAYING) return;

        Ball ball = board.getBall();
        CollisionResult collision = collisionDetector.detect(
                ball, board.getPaddle(), board.getActiveBricks(),
                board.getWidth(), board.getHeight());

        if (collision.isHitLeftWall() || collision.isHitRightWall()) {
            ball.setVelocity(ball.getVelocity().reflectX());
        }
        if (collision.isHitTopWall() || collision.isHitPaddle()) {
            ball.setVelocity(ball.getVelocity().reflectY());
        }
        if (collision.isHitBottom()) {
            state.loseLife();
            return;
        }
        if (collision.getHitBrick() != null) {
            Brick brick = collision.getHitBrick();
            brick.destroy();
            state.addScore(brick.getPoints());
            ball.setVelocity(ball.getVelocity().reflectY());
        }

        ball.move();
    }

    public void movePaddleLeft() {
        board.getPaddle().moveLeft(board.getWidth());
    }

    public void movePaddleRight() {
        board.getPaddle().moveRight(board.getWidth());
    }

    public void launchBall() {
        if (state.getPhase() == GameState.Phase.WAITING
                || state.getPhase() == GameState.Phase.BALL_LOST) {
            Paddle p = board.getPaddle();
            int bx = p.getX() + p.getWidth() / 2;
            board.setBall(new Ball(new Position(bx, p.getY() - 1), new Velocity(1, -1)));
        }
        state.setPhase(GameState.Phase.PLAYING);
    }
}
