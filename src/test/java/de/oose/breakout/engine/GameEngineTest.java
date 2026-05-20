package de.oose.breakout.engine;

import de.oose.breakout.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    private GameBoard board;
    private GameState state;
    private GameEngine engine;

    @BeforeEach
    void setUp() {
        board = new GameBoard(40, 24);
        board.setPaddle(new Paddle(15, 20, 8));
        board.setBall(new Ball(new Position(20, 12), new Velocity(1, 1)));
        board.setBricks(new ArrayList<>());
        state = new GameState(3);
        state.setPhase(GameState.Phase.PLAYING);
        engine = new GameEngine(board, state, new CollisionDetector());
    }

    @Test
    void ballDoesNotMoveWhileInWaitingPhase() {
        state.setPhase(GameState.Phase.WAITING);
        Position before = board.getBall().getPosition();
        engine.tick();
        assertEquals(before, board.getBall().getPosition());
    }

    @Test
    void launchBallChangesPhaseToPlaying() {
        state.setPhase(GameState.Phase.WAITING);
        engine.launchBall();
        assertEquals(GameState.Phase.PLAYING, state.getPhase());
    }

    @Test
    void tickMovesTheBall() {
        Position before = board.getBall().getPosition();
        engine.tick();
        assertNotEquals(before, board.getBall().getPosition());
    }

    @Test
    void tickReversesBallHorizontallyOnLeftWall() {
        board.setBall(new Ball(new Position(0, 10), new Velocity(-1, 1)));
        engine.tick();
        assertEquals(1, board.getBall().getVelocity().dx(), 0.001);
    }

    @Test
    void tickReversesBallVerticallyOnTopWall() {
        board.setBall(new Ball(new Position(10, 0), new Velocity(1, -1)));
        engine.tick();
        assertEquals(1, board.getBall().getVelocity().dy(), 0.001);
    }

    @Test
    void tickReversesBallVerticallyOnPaddleHit() {
        board.setBall(new Ball(new Position(18, 20), new Velocity(1, 1)));
        engine.tick();
        assertTrue(board.getBall().getVelocity().dy() < 0);
    }

    @Test
    void tickDestroysBrickOnHit() {
        Brick brick = new Brick(20, 12, 4, BrickColor.RED);
        board.setBricks(new ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(21, 12), new Velocity(0, 1)));
        engine.tick();
        assertTrue(brick.isDestroyed());
    }

    @Test
    void tickAddsScoreWhenBrickIsDestroyed() {
        Brick brick = new Brick(20, 12, 4, BrickColor.RED);
        board.setBricks(new ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(21, 12), new Velocity(0, 1)));
        engine.tick();
        assertEquals(BrickColor.RED.getPoints(), state.getScore());
    }

    @Test
    void tickLosesLifeWhenBallPassesBottom() {
        board.setBall(new Ball(new Position(10, 23), new Velocity(0, 1)));
        engine.tick();
        assertEquals(2, state.getLives());
    }

    @Test
    void launchAfterBallLostResetsBallAbovePaddle() {
        board.setBall(new Ball(new Position(10, 23), new Velocity(1, 1)));
        state.setPhase(GameState.Phase.BALL_LOST);
        engine.launchBall();
        assertEquals(GameState.Phase.PLAYING, state.getPhase());
        assertTrue(board.getBall().getPosition().y() < board.getPaddle().getY());
    }

    // paddle: x=15, y=20, width=8  →  leftEdge=15, rightEdge=22, center=19

    @Test
    void paddleHitAtLeftEdgeDeflectsBallLeft() {
        board.setBall(new Ball(new Position(15, 20), new Velocity(0, 1)));
        engine.tick();
        assertTrue(board.getBall().getVelocity().dx() < 0);
    }

    @Test
    void paddleHitAtRightEdgeDeflectsBallRight() {
        board.setBall(new Ball(new Position(22, 20), new Velocity(0, 1)));
        engine.tick();
        assertTrue(board.getBall().getVelocity().dx() > 0);
    }

    @Test
    void paddleHitAtCentreKeepsBallNearlyVertical() {
        board.setBall(new Ball(new Position(19, 20), new Velocity(0, 1)));
        engine.tick();
        Velocity v = board.getBall().getVelocity();
        assertTrue(Math.abs(v.dx()) < Math.abs(v.dy()));
    }

    @Test
    void movingRightPaddleAddsRightwardDxOnHit() {
        // Ball hits paddle centre; paddle moved right this frame
        board.setBall(new Ball(new Position(19, 20), new Velocity(0, 1)));
        engine.movePaddleRight();  // velocityX = 1
        engine.tick();
        assertTrue(board.getBall().getVelocity().dx() > 0);
    }

    @Test
    void paddleBouncePreservesSpeed() {
        board.setBall(new Ball(new Position(19, 20), new Velocity(1, 1)));
        double speedBefore = Math.hypot(1, 1);
        engine.tick();
        Velocity v = board.getBall().getVelocity();
        assertEquals(speedBefore, Math.hypot(v.dx(), v.dy()), 1e-9);
    }

    @Test
    void paddleVelocityIsResetAfterTick() {
        engine.movePaddleRight();
        engine.tick();  // no paddle collision — ball at (20,12) moving away
        assertEquals(0, board.getPaddle().getVelocityX());
    }

    @Test
    void ballHitsCloserBrickNotFartherOneOnSamePath() {
        // brickFar (y=3) is added first — would be returned under the old list-order code
        Brick brickFar  = new Brick(18, 3, 4, BrickColor.BLUE);
        Brick brickNear = new Brick(18, 5, 4, BrickColor.RED);
        board.setBricks(new java.util.ArrayList<>(List.of(brickFar, brickNear)));
        board.setBall(new Ball(new Position(19.0, 7.0), new Velocity(0.0, -4.0)));
        engine.tick();
        assertTrue(brickNear.isDestroyed());
        assertFalse(brickFar.isDestroyed());
    }

    @Test
    void ballWithFractionalVelocityHitsBrickAbovePaddle() {
        // Ball at y=10.0 with dy=-2.0 skips row 8 with old int-cast check
        Brick brick = new Brick(18, 8, 4, BrickColor.BLUE);
        board.setBricks(new java.util.ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(19.0, 10.0), new Velocity(0.5, -2.0)));
        engine.tick();
        assertTrue(brick.isDestroyed());
    }

    @Test
    void ballBouncingOffBrickFromAboveStaysNearBrickSurface() {
        // Ball at y=5.0 moving down (dy=+√2) hits brick at y=6.
        // With correct mirror-formula physics the ball should end up just above
        // the brick (y ≈ 5.586), NOT teleported 2 rows higher (y ≈ 3.586 is wrong).
        Brick brick = new Brick(18, 6, 4, BrickColor.RED);
        board.setBricks(new java.util.ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(19.0, 5.0), new Velocity(0.0, Math.sqrt(2))));
        engine.tick();
        assertTrue(brick.isDestroyed());
        double ballY = board.getBall().getPosition().y();
        assertTrue(ballY >= 5.0,
                "Ball should be above or at brick surface after bounce (y >= 5.0), was " + ballY);
        assertTrue(ballY < 6.0,
                "Ball should not have passed through brick (y < 6.0), was " + ballY);
    }

    @Test
    void ballBouncingOffBrickFromBelowStaysNearBrickSurface() {
        // Ball at y=7.413 moving up (dy=-√2) hits brick at y=6.
        // Correct: ball ends up just below the brick (y ≈ 6.001), NOT at y ≈ 8.827.
        Brick brick = new Brick(18, 6, 4, BrickColor.RED);
        board.setBricks(new java.util.ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(19.0, 7.413), new Velocity(0.0, -Math.sqrt(2))));
        engine.tick();
        assertTrue(brick.isDestroyed());
        double ballY = board.getBall().getPosition().y();
        assertTrue(ballY > 6.0,
                "Ball should be below brick surface after upward bounce (y > 6.0), was " + ballY);
        assertTrue(ballY <= 7.5,
                "Ball should not have overshot far below brick (y <= 7.5), was " + ballY);
    }

    @Test
    void ballBouncingOffTopWallLandsNearTopSurface() {
        // Ball at y=0.5 moving up (dy=-1) hits top wall (y=0).
        // Correct mirror position: y = 0.5 (symmetric around y=0), NOT y=-0.5.
        board.setBall(new Ball(new Position(10, 0.5), new Velocity(0, -1)));
        engine.tick();
        double ballY = board.getBall().getPosition().y();
        assertTrue(ballY > 0.0,
                "After top-wall bounce, ball should be inside the board (y > 0), was " + ballY);
        assertTrue(ballY <= 1.0,
                "Ball should stay near top wall after bounce (y <= 1.0), was " + ballY);
    }
}
