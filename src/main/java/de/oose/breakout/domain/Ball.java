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
        position = position.translate(velocity);
    }

    public void setVelocity(Velocity velocity) {
        this.velocity = velocity;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
