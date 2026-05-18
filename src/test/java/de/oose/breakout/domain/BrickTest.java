package de.oose.breakout.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BrickTest {

    @Test
    void newBrickIsNotDestroyed() {
        Brick brick = new Brick(2, 3, 4, BrickColor.BLUE);
        assertFalse(brick.isDestroyed());
    }

    @Test
    void destroyedBrickIsDestroyed() {
        Brick brick = new Brick(2, 3, 4, BrickColor.BLUE);
        brick.destroy();
        assertTrue(brick.isDestroyed());
    }

    @Test
    void brickPointsComeFromColor() {
        Brick yellowBrick = new Brick(0, 0, 4, BrickColor.YELLOW);
        Brick goldBrick   = new Brick(0, 0, 4, BrickColor.GOLD);
        assertEquals(20,  yellowBrick.getPoints());
        assertEquals(100, goldBrick.getPoints());
    }
}
