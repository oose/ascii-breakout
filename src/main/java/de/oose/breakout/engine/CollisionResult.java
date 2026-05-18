package de.oose.breakout.engine;

import de.oose.breakout.domain.Brick;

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

    public static CollisionResult none() {
        return new CollisionResult(false, false, false, false, false, null);
    }

    public static CollisionResult wallLeft() {
        return new CollisionResult(true, false, false, false, false, null);
    }

    public static CollisionResult wallRight() {
        return new CollisionResult(false, true, false, false, false, null);
    }

    public static CollisionResult wallTop() {
        return new CollisionResult(false, false, true, false, false, null);
    }

    public static CollisionResult bottom() {
        return new CollisionResult(false, false, false, true, false, null);
    }

    public static CollisionResult paddle() {
        return new CollisionResult(false, false, false, false, true, null);
    }

    public static CollisionResult brick(Brick brick) {
        return new CollisionResult(false, false, false, false, false, brick);
    }

    public boolean isHitLeftWall() { return hitLeftWall; }
    public boolean isHitRightWall() { return hitRightWall; }
    public boolean isHitTopWall() { return hitTopWall; }
    public boolean isHitBottom() { return hitBottom; }
    public boolean isHitPaddle() { return hitPaddle; }
    public Brick getHitBrick() { return hitBrick; }

    public boolean isNone() {
        return !hitLeftWall && !hitRightWall && !hitTopWall
            && !hitBottom && !hitPaddle && hitBrick == null;
    }
}
