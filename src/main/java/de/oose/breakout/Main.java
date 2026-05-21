package de.oose.breakout;

import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;
import de.oose.breakout.engine.CollisionDetector;
import de.oose.breakout.engine.GameEngine;
import de.oose.breakout.input.InputSource;
import de.oose.breakout.input.TerminalInputSource;
import de.oose.breakout.rendering.AsciiRenderer;
import de.oose.breakout.rendering.Renderer;

/**
 * Entry point. Wires together the domain, engine, renderer, and input source,
 * then drives the game loop at a fixed tick rate.
 */
public class Main {

    private static final int TICK_MILLIS = 100;

    /**
     * Starts the game.
     *
     * @param args command-line arguments (unused)
     * @throws InterruptedException if the tick sleep is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        GameBoard board = GameBoard.createDefault();
        GameState state = new GameState(3);
        CollisionDetector detector = new CollisionDetector();
        GameEngine engine = new GameEngine(board, state, detector);
        Renderer renderer = new AsciiRenderer(System.out);
        InputSource input = new TerminalInputSource();

        System.out.print("\033[2J\033[H");

        while (state.getPhase() != GameState.Phase.GAME_OVER) {
            InputSource.Command cmd;
            while ((cmd = input.readCommand()) != InputSource.Command.NONE) {
                switch (cmd) {
                    case MOVE_LEFT  -> engine.movePaddleLeft();
                    case MOVE_RIGHT -> engine.movePaddleRight();
                    case LAUNCH     -> engine.launchBall();
                    case QUIT       -> { return; }
                    default         -> {}
                }
            }
            engine.tick();
            System.out.print("\033[H");
            renderer.render(board, state);
            if (state.getPhase() == GameState.Phase.WAITING
                    || state.getPhase() == GameState.Phase.BALL_LOST) {
                System.out.println("  Press SPACE to launch");
            } else {
                System.out.println("                       ");
            }
            Thread.sleep(TICK_MILLIS);
        }

        System.out.println("GAME OVER  Final score: " + state.getScore());
    }
}
