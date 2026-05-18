package de.oose.breakout.domain;

public class Ball {

    private Position position;
    private Velocity velocity;

    public Ball(Position position, Velocity velocity) {
        this.position = position;
        this.velocity = velocity;
    }

    public Position getPosition() { return position; }
    public Velocity getVelocity() { return velocity; }

    public void move() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void setVelocity(Velocity velocity) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
