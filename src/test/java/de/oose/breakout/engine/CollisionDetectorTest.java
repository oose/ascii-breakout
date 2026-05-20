package de.oose.breakout.engine;

import de.oose.breakout.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CollisionDetectorTest {

    private CollisionDetector detector;
    private Paddle paddle;
    private static final int W = 40;
    private static final int H = 24;

    @BeforeEach
    void setUp() {
        detector = new CollisionDetector();
        paddle = new Paddle(15, 20, 8);
    }

    @Test
    void ballHittingLeftWallIsDetected() {
        Ball ball = new Ball(new Position(0, 10), new Velocity(-1, 0));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitLeftWall());
    }

    @Test
    void ballHittingRightWallIsDetected() {
        Ball ball = new Ball(new Position(W - 1, 10), new Velocity(1, 0));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitRightWall());
    }

    @Test
    void ballHittingTopWallIsDetected() {
        Ball ball = new Ball(new Position(10, 0), new Velocity(0, -1));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitTopWall());
    }

    @Test
    void ballPassingBottomEdgeIsDetected() {
        Ball ball = new Ball(new Position(10, H - 1), new Velocity(0, 1));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitBottom());
    }

    @Test
    void ballHittingPaddleIsDetected() {
        Ball ball = new Ball(new Position(18, 20), new Velocity(0, 1));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitPaddle());
    }

    @Test
    void ballHittingBrickIsDetected() {
        Brick brick = new Brick(5, 3, 4, BrickColor.RED);
        Ball ball = new Ball(new Position(6, 3), new Velocity(0, 1));
        CollisionResult result = detector.detect(ball, paddle, List.of(brick), W, H);
        assertSame(brick, result.getHitBrick());
    }

    @Test
    void noCollisionWhenBallIsInCenter() {
        Ball ball = new Ball(new Position(20, 12), new Velocity(1, 1));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isNone());
    }

    @Test
    void ballWithFractionalVelocitySkippingBrickRowIsDetected() {
        // ball at y=5.0 with dy=-2.0 → next y=3.0; crosses row 4 mid-flight
        // old code: (int) 5.0 = 5 ≠ 4 → misses
        Brick brick = new Brick(5, 4, 4, BrickColor.RED);
        Ball ball = new Ball(new Position(6.0, 5.0), new Velocity(0.5, -2.0));
        CollisionResult result = detector.detect(ball, paddle, List.of(brick), W, H);
        assertSame(brick, result.getHitBrick());
    }

    @Test
    void ballCrossingBrickRowInGapBetweenAdjacentBricksIsDetected() {
        // Two bricks: brick0 at x=1 width=4 (covers [1,4]), brick1 at x=5 width=4 (covers [5,8]).
        // Old check: xb <= getX()+width-1 leaves a gap for 4 < xb < 5.
        // Ball trajectory crosses the row at xb ≈ 4.5 — must hit brick0 (half-open [1,5)).
        Brick brick0 = new Brick(1, 4, 4, BrickColor.RED);
        Brick brick1 = new Brick(5, 4, 4, BrickColor.BLUE);
        // Ball at x=3.5, y=5 with dx=1, dy=-1: xAtRow(3.5, 1, -1, 4, 5) = 3.5 + (4-5)/(-1)*1 = 4.5
        Ball ball = new Ball(new Position(3.5, 5.0), new Velocity(1.0, -1.0));
        CollisionResult result = detector.detect(ball, paddle, List.of(brick0, brick1), W, H);
        assertNotNull(result.getHitBrick(),
                "Ball crossing row at xb=4.5 (inter-brick gap) should still hit a brick");
    }

    @Test
    void ballCrossingPaddleRowAtRightHalfCellIsDetected() {
        // Paddle at x=15 width=8: old check xp <= getRightEdge()=22 misses xp in (22,23).
        // Ball at x=21.5 with dx=1, dy=1: xAtRow crosses paddle row at xp=22.5.
        Ball ball = new Ball(new Position(21.5, 19.0), new Velocity(1.0, 1.0));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitPaddle(),
                "Ball crossing paddle row at xp=22.5 (right half-cell) should hit paddle");
    }

    @Test
    void ballCloserToCurrentPositionIsHitBeforeBrickFartherAway() {
        // far brick (y=3) is first in the list — exposes list-order bug
        Brick brickFar  = new Brick(5, 3, 4, BrickColor.BLUE);
        Brick brickNear = new Brick(5, 5, 4, BrickColor.RED);
        Ball ball = new Ball(new Position(6.0, 7.0), new Velocity(0.0, -4.0));
        CollisionResult result = detector.detect(ball, paddle, List.of(brickFar, brickNear), W, H);
        assertSame(brickNear, result.getHitBrick());
    }

    @Test
    void ballWithFractionalVelocityHittingPaddleIsDetected() {
        // ball at y=19.5 with dy=1.5 → next y=21.0; crosses paddle row 20 mid-flight
        // old code: (int) 19.5 = 19 ≠ 20 → misses
        Ball ball = new Ball(new Position(18.0, 19.5), new Velocity(0.5, 1.5));
        CollisionResult result = detector.detect(ball, paddle, List.of(), W, H);
        assertTrue(result.isHitPaddle());
    }
}
