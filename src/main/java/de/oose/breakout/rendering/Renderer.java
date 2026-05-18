package de.oose.breakout.rendering;

import de.oose.breakout.domain.GameBoard;
import de.oose.breakout.domain.GameState;

public interface Renderer {
    void render(GameBoard board, GameState state);
}
