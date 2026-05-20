package de.oose.breakout.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaddleTest {

    @Test
    void paddleRightEdgeIsXPlusWidthMinusOne() {
        Paddle paddle = new Paddle(5, 20, 8);
        assertEquals(12, paddle.getRightEdge());
    }

    @Test
    void paddleMovesLeftByOne() {
        Paddle paddle = new Paddle(10, 20, 8);
        paddle.moveLeft(40);
        assertEquals(9, paddle.getX());
    }

    @Test
    void paddleDoesNotMoveLeftBeyondBoardBorder() {
        Paddle paddle = new Paddle(1, 20, 8);
        paddle.moveLeft(40);
        assertEquals(1, paddle.getX());
    }

    @Test
    void paddleMovesRightByOne() {
        Paddle paddle = new Paddle(10, 20, 8);
        paddle.moveRight(40);
        assertEquals(11, paddle.getX());
    }

    @Test
    void paddleDoesNotMoveRightBeyondBoardBorder() {
        // board width 40: right border at col 39, so rightEdge must stay <= 38
        Paddle paddle = new Paddle(31, 20, 8); // rightEdge = 38, already at limit
        paddle.moveRight(40);
        assertEquals(31, paddle.getX());
    }

    @Test
    void movingRightIncrementsPaddleVelocity() {
        Paddle paddle = new Paddle(10, 20, 8);
        paddle.moveRight(40);
        paddle.moveRight(40);
        assertEquals(2, paddle.getVelocityX());
    }

    @Test
    void movingLeftDecrementsPaddleVelocity() {
        Paddle paddle = new Paddle(10, 20, 8);
        paddle.moveLeft(40);
        paddle.moveLeft(40);
        assertEquals(-2, paddle.getVelocityX());
    }

    @Test
    void resetVelocityZeroesVelocity() {
        Paddle paddle = new Paddle(10, 20, 8);
        paddle.moveRight(40);
        paddle.resetVelocity();
        assertEquals(0, paddle.getVelocityX());
    }
}
