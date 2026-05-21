package de.oose.breakout.domain;

/**
 * The ball that bounces around the play field.
 */
public class Ball {

    private Position position;
    private Velocity velocity;

    /**
     * Creates a ball at the given position moving with the given velocity.
     *
     * @param position initial position
     * @param velocity initial velocity
     */
    public Ball(Position position, Velocity velocity) {
        this.position = position;
        this.velocity = velocity;
    }

    /** Returns the current position. */
    public Position getPosition() { return position; }

    /** Returns the current velocity. */
    public Velocity getVelocity() { return velocity; }

    /** Advances the ball one tick by translating its position by the current velocity. */
    public void move() {
        position = position.translate(velocity);
    }

    /**
     * Replaces the ball's velocity (called by the engine after a collision).
     *
     * @param velocity the new velocity
     */
    public void setVelocity(Velocity velocity) {
        this.velocity = velocity;
    }

    /**
     * Teleports the ball to the given position (called by the engine to apply
     * sub-tick reflection after a collision).
     *
     * @param position the new position
     */
    public void setPosition(Position position) {
        this.position = position;
    }
}
