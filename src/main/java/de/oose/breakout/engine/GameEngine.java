package de.oose.breakout.engine;

import de.oose.breakout.domain.Ball;
import de.oose.breakout.domain.Brick;
import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;
import de.oose.breakout.domain.Paddle;
import de.oose.breakout.domain.Position;
import de.oose.breakout.domain.Velocity;

/**
 * Orchestrates the game loop: advances physics by one tick, applies collision
 * responses, updates {@link GameState}, and delegates paddle input.
 */
public class GameEngine {

    private static final double HIT_INFLUENCE   = 0.75;
    private static final double PADDLE_INFLUENCE = 0.3;
    private static final double MAX_DX_RATIO     = 0.9;

    private final GameBoard board;
    private final GameState state;
    private final CollisionDetector collisionDetector;

    /**
     * Creates an engine operating on the given board and state.
     *
     * @param board               the play field
     * @param state               the game session state
     * @param collisionDetector   stateless collision detector
     */
    public GameEngine(GameBoard board, GameState state,
                      CollisionDetector collisionDetector) {
        this.board = board;
        this.state = state;
        this.collisionDetector = collisionDetector;
    }

    /** Returns the board this engine operates on. */
    public GameBoard getBoard() { return board; }

    /** Returns the game state this engine updates. */
    public GameState getState() { return state; }

    /**
     * Advances the game by one tick when the phase is {@link GameState.Phase#PLAYING}.
     * <ol>
     *   <li>Detects collisions for the next ball position.</li>
     *   <li>Applies velocity reflections for the hit surface.</li>
     *   <li>Mirrors the ball's position around the hit surface to avoid overshoot.</li>
     *   <li>Destroys the hit brick and awards points.</li>
     *   <li>Loses a life if the ball exits through the bottom.</li>
     * </ol>
     */
    public void tick() {
        if (state.getPhase() != GameState.Phase.PLAYING) return;

        Ball ball = board.getBall();
        Velocity origV = ball.getVelocity();

        CollisionResult collision = collisionDetector.detect(
                ball, board.getPaddle(), board.getActiveBricks(),
                board.getWidth(), board.getHeight());

        if (collision.isHitLeftWall() || collision.isHitRightWall()) {
            ball.setVelocity(ball.getVelocity().reflectX());
        }
        if (collision.isHitTopWall()) {
            ball.setVelocity(ball.getVelocity().reflectY());
        }
        if (collision.isHitPaddle()) {
            ball.setVelocity(computePaddleBounce(ball, board.getPaddle()));
        }
        if (collision.isHitBottom()) {
            state.loseLife();
            board.getPaddle().resetVelocity();
            return;
        }
        if (collision.getHitBrick() != null) {
            Brick brick = collision.getHitBrick();
            brick.destroy();
            state.addScore(brick.getPoints());
            ball.setVelocity(ball.getVelocity().reflectY());
        }

        // Compute raw next position using original (pre-reflection) velocity, then
        // mirror around the collision surface so the ball lands at the physically
        // correct sub-tick position instead of overshooting by a full tick.
        double rawNx = ball.getPosition().x() + origV.dx();
        double rawNy = ball.getPosition().y() + origV.dy();
        double nx = rawNx;
        double ny = rawNy;

        if (collision.isHitLeftWall())  nx = -rawNx;
        if (collision.isHitRightWall()) nx = 2.0 * (board.getWidth() - 1) - rawNx;
        if (collision.isHitTopWall())   ny = -rawNy;
        if (collision.isHitPaddle())    ny = 2.0 * board.getPaddle().getY() - rawNy;
        if (collision.getHitBrick() != null)
            ny = 2.0 * collision.getHitBrick().getY() - rawNy;

        ball.setPosition(new Position(nx, ny));
        board.getPaddle().resetVelocity();
    }

    private Velocity computePaddleBounce(Ball ball, Paddle paddle) {
        double speed = Math.hypot(ball.getVelocity().dx(), ball.getVelocity().dy());
        double center = paddle.getX() + paddle.getWidth() / 2.0;
        double t = (ball.getPosition().x() - center) / (paddle.getWidth() / 2.0);
        double newDx = t * speed * HIT_INFLUENCE + paddle.getVelocityX() * PADDLE_INFLUENCE;
        newDx = Math.max(-speed * MAX_DX_RATIO, Math.min(speed * MAX_DX_RATIO, newDx));
        double newDy = -Math.sqrt(speed * speed - newDx * newDx);
        return new Velocity(newDx, newDy);
    }

    /** Moves the paddle one column to the left if not at the left wall. */
    public void movePaddleLeft() {
        board.getPaddle().moveLeft(board.getWidth());
    }

    /** Moves the paddle one column to the right if not at the right wall. */
    public void movePaddleRight() {
        board.getPaddle().moveRight(board.getWidth());
    }

    /**
     * Places the ball above the paddle center and transitions the phase to
     * {@link GameState.Phase#PLAYING}. Also re-launches after a
     * {@link GameState.Phase#BALL_LOST} event.
     */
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
