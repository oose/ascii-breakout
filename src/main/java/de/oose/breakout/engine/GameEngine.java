package de.oose.breakout.engine;

import de.oose.breakout.domain.Ball;
import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;

public class GameEngine {

    private final GameBoard board;
    private final GameState state;
    private final CollisionDetector collisionDetector;

    public GameEngine(GameBoard board, GameState state,
                      CollisionDetector collisionDetector) {
        this.board = board;
        this.state = state;
        this.collisionDetector = collisionDetector;
    }

    public GameBoard getBoard() { return board; }
    public GameState getState() { return state; }

    public void tick() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void movePaddleLeft() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void movePaddleRight() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void launchBall() {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
