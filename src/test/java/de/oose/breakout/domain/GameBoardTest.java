package de.oose.breakout.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameBoardTest {

    @Test
    void defaultBoardHasCorrectDimensions() {
        GameBoard board = GameBoard.createDefault();
        assertEquals(GameBoard.DEFAULT_WIDTH,  board.getWidth());
        assertEquals(GameBoard.DEFAULT_HEIGHT, board.getHeight());
    }

    @Test
    void activeBricksExcludesDestroyedBricks() {
        GameBoard board = new GameBoard(40, 24);
        Brick alive     = new Brick(1, 2, 4, BrickColor.RED);
        Brick destroyed = new Brick(5, 2, 4, BrickColor.GREEN);
        destroyed.destroy();
        board.setBricks(List.of(alive, destroyed));

        List<Brick> active = board.getActiveBricks();

        assertEquals(1, active.size());
        assertSame(alive, active.get(0));
    }

    @Test
    void defaultBoardHasFiveRowsOfBricks() {
        GameBoard board = GameBoard.createDefault();
        long distinctRows = board.getBricks().stream()
            .mapToInt(Brick::getY)
            .distinct()
            .count();
        assertEquals(GameBoard.BRICK_ROWS, distinctRows);
    }
}
