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
}
