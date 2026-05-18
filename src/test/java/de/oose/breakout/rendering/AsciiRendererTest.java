package de.oose.breakout.rendering;

import de.oose.breakout.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AsciiRendererTest {

    private AsciiRenderer renderer;
    private GameBoard board;
    private GameState state;

    @BeforeEach
    void setUp() {
        renderer = new AsciiRenderer(System.out);
        board = new GameBoard(20, 10);
        board.setPaddle(new Paddle(6, 8, 6));
        board.setBall(new Ball(new Position(10, 5), new Velocity(1, 1)));
        board.setBricks(new ArrayList<>());
        state = new GameState(3);
    }

    @Test
    void renderedFrameContainsBorderChars() {
        String frame = renderer.renderToString(board, state);
        assertTrue(frame.contains("+"));
        assertTrue(frame.contains("-"));
        assertTrue(frame.contains("|"));
    }

    @Test
    void renderedFrameShowsBallPosition() {
        String frame = renderer.renderToString(board, state);
        assertTrue(frame.contains("O"), "Expected ball character 'O' in frame");
    }

    @Test
    void renderedFrameShowsPaddleAtCorrectRow() {
        String frame = renderer.renderToString(board, state);
        String[] lines = frame.split("\n");
        // HUD is line 0, then border+grid follow; paddle is at row 8 → line index 9
        String paddleRow = lines[9]; // HUD + row 8
        assertTrue(paddleRow.contains("="), "Expected paddle '=' on row 8");
    }

    @Test
    void renderedFrameShowsActiveBricks() {
        board.setBricks(List.of(new Brick(2, 2, 4, BrickColor.RED)));
        String frame = renderer.renderToString(board, state);
        assertTrue(frame.contains("R"), "Expected brick char 'R' in frame");
    }

    @Test
    void destroyedBrickIsNotRendered() {
        Brick brick = new Brick(2, 2, 4, BrickColor.RED);
        brick.destroy();
        board.setBricks(List.of(brick));
        String frame = renderer.renderToString(board, state);
        assertFalse(frame.contains("R"), "Destroyed brick should not appear in frame");
    }

    @Test
    void hudLineShowsScoreAndLives() {
        state.addScore(80);
        String frame = renderer.renderToString(board, state);
        String hudLine = frame.split("\n")[0];
        assertTrue(hudLine.contains("80"),  "HUD should show score");
        assertTrue(hudLine.contains("3"),   "HUD should show lives");
        assertTrue(hudLine.contains("Score"), "HUD should contain label Score");
        assertTrue(hudLine.contains("Lives"), "HUD should contain label Lives");
    }
}
