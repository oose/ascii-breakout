package de.oose.breakout.engine;

import de.oose.breakout.domain.Brick;

/**
 * Immutable value object describing what (if anything) the ball collided with
 * during a single tick. At most one surface is reported per tick.
 *
 * <p>Obtain instances via the static factory methods.
 */
public final class CollisionResult {

    private final boolean hitLeftWall;
    private final boolean hitRightWall;
    private final boolean hitTopWall;
    private final boolean hitBottom;
    private final boolean hitPaddle;
    private final Brick hitBrick;

    private CollisionResult(boolean hitLeftWall, boolean hitRightWall,
                            boolean hitTopWall, boolean hitBottom,
                            boolean hitPaddle, Brick hitBrick) {
        this.hitLeftWall = hitLeftWall;
        this.hitRightWall = hitRightWall;
        this.hitTopWall = hitTopWall;
        this.hitBottom = hitBottom;
        this.hitPaddle = hitPaddle;
        this.hitBrick = hitBrick;
    }

    /** Returns a result representing no collision. */
    public static CollisionResult none() {
        return new CollisionResult(false, false, false, false, false, null);
    }

    /** Returns a result representing a collision with the left wall. */
    public static CollisionResult wallLeft() {
        return new CollisionResult(true, false, false, false, false, null);
    }

    /** Returns a result representing a collision with the right wall. */
    public static CollisionResult wallRight() {
        return new CollisionResult(false, true, false, false, false, null);
    }

    /** Returns a result representing a collision with the top wall. */
    public static CollisionResult wallTop() {
        return new CollisionResult(false, false, true, false, false, null);
    }

    /** Returns a result representing the ball reaching the bottom (life lost). */
    public static CollisionResult bottom() {
        return new CollisionResult(false, false, false, true, false, null);
    }

    /** Returns a result representing a collision with the paddle. */
    public static CollisionResult paddle() {
        return new CollisionResult(false, false, false, false, true, null);
    }

    /**
     * Returns a result representing a collision with the given brick.
     *
     * @param brick the brick that was hit
     */
    public static CollisionResult brick(Brick brick) {
        return new CollisionResult(false, false, false, false, false, brick);
    }

    /** Returns {@code true} if the ball hit the left wall. */
    public boolean isHitLeftWall() { return hitLeftWall; }

    /** Returns {@code true} if the ball hit the right wall. */
    public boolean isHitRightWall() { return hitRightWall; }

    /** Returns {@code true} if the ball hit the top wall. */
    public boolean isHitTopWall() { return hitTopWall; }

    /** Returns {@code true} if the ball reached the bottom (life lost). */
    public boolean isHitBottom() { return hitBottom; }

    /** Returns {@code true} if the ball hit the paddle. */
    public boolean isHitPaddle() { return hitPaddle; }

    /**
     * Returns the brick that was hit, or {@code null} if no brick was hit.
     */
    public Brick getHitBrick() { return hitBrick; }

    /** Returns {@code true} if no collision was detected. */
    public boolean isNone() {
        return !hitLeftWall && !hitRightWall && !hitTopWall
            && !hitBottom && !hitPaddle && hitBrick == null;
    }
}
