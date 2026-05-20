package de.oose.breakout.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BallTest {

    @Test
    void ballMovesOneTickByItsVelocity() {
        Ball ball = new Ball(new Position(5, 10), new Velocity(2, -1));
        ball.move();
        assertEquals(new Position(7, 9), ball.getPosition());
    }

    @Test
    void velocityCanBeReflectedOnXAxis() {
        Velocity v = new Velocity(3, -2);
        assertEquals(new Velocity(-3, -2), v.reflectX());
    }

    @Test
    void velocityCanBeReflectedOnYAxis() {
        Velocity v = new Velocity(3, -2);
        assertEquals(new Velocity(3, 2), v.reflectY());
    }

    @Test
    void setVelocityChangesTheBallsVelocity() {
        Ball ball = new Ball(new Position(5, 5), new Velocity(1, 1));
        ball.setVelocity(new Velocity(-1, 1));
        assertEquals(new Velocity(-1, 1), ball.getVelocity());
    }

    @Test
    void setPositionChangesTheBallsPosition() {
        Ball ball = new Ball(new Position(5, 5), new Velocity(1, 1));
        ball.setPosition(new Position(10, 3));
        assertEquals(new Position(10, 3), ball.getPosition());
    }
}
