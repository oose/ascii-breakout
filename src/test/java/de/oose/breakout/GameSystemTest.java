package de.oose.breakout;

import de.oose.breakout.domain.*;
import de.oose.breakout.engine.CollisionDetector;
import de.oose.breakout.engine.GameEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * End-to-end tests that drive multiple ticks with no I/O and no Thread.sleep().
 * Each test sets up a deterministic board state, runs engine.tick() N times,
 * and asserts on GameBoard / GameState outcomes.
 */
class GameSystemTest {

    private static final int W = 40;
    private static final int H = 24;

    private GameBoard board;
    private GameState state;
    private GameEngine engine;

    @BeforeEach
    void setUp() {
        board = new GameBoard(W, H);
        board.setPaddle(new Paddle(15, 20, 8));  // centre ≈ x=19
        board.setBricks(new ArrayList<>());
        state = new GameState(3);
        state.setPhase(GameState.Phase.PLAYING);
        engine = new GameEngine(board, state, new CollisionDetector());
    }

    private void runTicks(int n) {
        for (int i = 0; i < n; i++) engine.tick();
    }

    // ─────────────────────────────────────────
    // Scenario 1: straight shot destroys a brick
    // ─────────────────────────────────────────
    @Test
    void ballAimedStraightAtBrickDestroysItAndAddsScore() {
        Brick brick = new Brick(18, 6, 4, BrickColor.RED);
        board.setBricks(new ArrayList<>(List.of(brick)));
        // Ball at x=19 (inside brick x=18..21), y=15, moving straight up.
        // Distance to brick row 6 = 9; reaches it in 9 ticks (dy=-1 integer steps).
        board.setBall(new Ball(new Position(19, 15), new Velocity(0, -1)));

        runTicks(9);

        assertTrue(brick.isDestroyed(), "Brick should be destroyed after ball reaches it");
        assertEquals(BrickColor.RED.getPoints(), state.getScore(),
                "Score should equal the brick's point value");
    }

    // ─────────────────────────────────────────
    // Scenario 2: top-wall bounce reverses dy
    // ─────────────────────────────────────────
    @Test
    void ballBouncesOffTopWallAndReversesVerticalDirection() {
        // No bricks. Ball at y=5, dy=-1. After 5 ticks it hits y=0.
        board.setBall(new Ball(new Position(19, 5), new Velocity(0, -1)));

        runTicks(6);

        assertTrue(board.getBall().getVelocity().dy() > 0,
                "Ball should be moving downward after top-wall bounce");
        assertTrue(board.getBall().getPosition().y() > 0,
                "Ball should be inside the board after bounce");
    }

    // ─────────────────────────────────────────
    // Scenario 3: left-wall bounce reverses dx
    // ─────────────────────────────────────────
    @Test
    void ballBouncesOffLeftWallAndReversesHorizontalDirection() {
        // Ball at x=2, dx=-1. After 2 ticks it crosses x=0.
        board.setBall(new Ball(new Position(2, 12), new Velocity(-1, 0)));

        runTicks(3);

        assertTrue(board.getBall().getVelocity().dx() > 0,
                "Ball should be moving rightward after left-wall bounce");
    }

    // ─────────────────────────────────────────
    // Scenario 4: ball misses paddle → life lost
    // ─────────────────────────────────────────
    @Test
    void ballMissingPaddleCausesLifeLoss() {
        // Paddle at x=15..22; ball aimed far left of it (x=3), moving straight down.
        board.setBall(new Ball(new Position(3, 19), new Velocity(0, 1)));

        runTicks(5);  // reaches bottom (y=23) within 4 ticks

        assertNotEquals(GameState.Phase.PLAYING, state.getPhase(),
                "Phase should change after ball reaches bottom");
        assertTrue(state.getLives() < 3, "Life count should decrease");
    }

    // ─────────────────────────────────────────
    // Scenario 5: ball hits paddle → bounces upward
    // ─────────────────────────────────────────
    @Test
    void ballHittingPaddleBouncesUpward() {
        // Paddle centre ≈ x=19, y=20. Ball at centre, 2 rows above.
        board.setBall(new Ball(new Position(19, 18), new Velocity(0, 1)));

        runTicks(3);

        assertTrue(board.getBall().getVelocity().dy() < 0,
                "Ball should be moving upward after paddle bounce");
    }

    // ─────────────────────────────────────────
    // Scenario 6 (regression): ball lands near brick surface after bounce from above
    // ─────────────────────────────────────────
    @Test
    void ballBouncingOffBrickFromAboveLandsNearBrickSurface() {
        // Ball above brick (small y) moving down: the mirror formula must place the
        // ball just above the surface, not 2+ rows above it (old bug).
        Brick brick = new Brick(18, 6, 4, BrickColor.RED);
        board.setBricks(new ArrayList<>(List.of(brick)));
        board.setBall(new Ball(new Position(19.0, 5.0), new Velocity(0.0, Math.sqrt(2))));

        runTicks(1);

        assertTrue(brick.isDestroyed(), "Brick should be destroyed");
        double ballY = board.getBall().getPosition().y();
        assertTrue(ballY >= 5.0 && ballY < 6.0,
                "Ball should be just above the brick surface (5.0 ≤ y < 6.0), was " + ballY);
    }

    // ─────────────────────────────────────────
    // Scenario 7 (regression): of two adjacent brick rows, only the nearer one is hit
    // ─────────────────────────────────────────
    @Test
    void ballApproachingTwoAdjacentBrickRowsFromBelowHitsNearerRowOnly() {
        // Ball at y=7 moving up at dy=-√2. Next y ≈ 5.586 so it crosses y=6 but
        // NOT y=5 (min of trajectory = 5.586 > 5). Only the y=6 brick should be hit.
        Brick brickBottom = new Brick(18, 6, 4, BrickColor.RED);
        Brick brickAbove  = new Brick(18, 5, 4, BrickColor.BLUE);
        board.setBricks(new ArrayList<>(List.of(brickBottom, brickAbove)));
        board.setBall(new Ball(new Position(19.0, 7.0), new Velocity(0.0, -Math.sqrt(2))));

        runTicks(1);

        assertTrue(brickBottom.isDestroyed(), "Nearer brick (y=6) should be destroyed");
        assertFalse(brickAbove.isDestroyed(), "Farther brick (y=5) should not be touched");
    }

    // ─────────────────────────────────────────
    // Scenario 8: all bricks cleared → board empty, score tallied
    // ─────────────────────────────────────────
    @Test
    void destroyingAllBricksLeavesActiveBricksEmptyAndScoreCorrect() {
        // Two bricks on the same row, one directly above the other flight path.
        Brick brick1 = new Brick(18, 6, 4, BrickColor.RED);
        Brick brick2 = new Brick(18, 4, 4, BrickColor.BLUE);
        board.setBricks(new ArrayList<>(List.of(brick1, brick2)));
        // Ball starts between the two bricks, aimed upward. It hits brick2 first,
        // bounces back down past brick1's row (already destroyed would not help;
        // we need it to also destroy brick1).
        // Simpler: position the ball below both bricks, use integer velocity.
        // Ball at y=8, dy=-1. Tick 2: crosses y=6 → hits brick1.
        // After bounce: ball moves downward (now brick1 gone).
        // Ball eventually bounces back and approaches y=4 from below.
        // Use a wider setup: start from y=10, the ball will hit y=6, bounce,
        // then come back from the top and hit y=4.
        board.setBall(new Ball(new Position(19, 10), new Velocity(0, -1)));
        // Run enough ticks for both bricks to be destroyed
        // Tick 4: ball at y=7, ny=6 → hits brick1 at y=6.
        // After bounce: dy=+1, ball at y=6 (mirror: 2*6-6=6).
        // Ball moves down: y=7, 8, 9, ..., 20 → hits paddle.
        // After paddle bounce (centre hit, no dx): dy=-1 again.
        // Ball moves up: y=19, 18, ..., 5 → at y=5, ny=4 → hits brick2 at y=4.
        // Total ticks: 4 (first hit) + 1 (to y=6) + 14 (to paddle at y=20) + 1 (paddle) + 16 (to y=4) = ~36
        // Run 60 ticks to be safe.
        runTicks(60);

        assertTrue(board.getActiveBricks().isEmpty(), "All bricks should be destroyed");
        int expectedScore = BrickColor.RED.getPoints() + BrickColor.BLUE.getPoints();
        assertEquals(expectedScore, state.getScore(), "Score should be sum of both brick values");
    }
}
