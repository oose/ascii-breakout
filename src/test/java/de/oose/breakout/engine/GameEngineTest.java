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
        assertEquals(-1, board.getBall().getVelocity().dy(), 0.001);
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
}
