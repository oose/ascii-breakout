package de.oose.breakout.rendering;

import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;

/**
 * Writes the current game frame to an output destination.
 */
public interface Renderer {

    /**
     * Renders a single frame for the given board and state.
     *
     * @param board the play field to render
     * @param state the HUD data (score, lives, level) to render
     */
    void render(GameBoard board, GameState state);
}
