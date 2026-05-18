package de.oose.breakout.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    @Test
    void initialPhaseIsWaiting() {
        GameState state = new GameState(3);
        assertEquals(GameState.Phase.WAITING, state.getPhase());
    }

    @Test
    void losingLifeDecrementsLivesCount() {
        GameState state = new GameState(3);
        state.loseLife();
        assertEquals(2, state.getLives());
    }

    @Test
    void losingLastLifeTransitionsToGameOver() {
        GameState state = new GameState(1);
        state.loseLife();
        assertEquals(GameState.Phase.GAME_OVER, state.getPhase());
    }

    @Test
    void losingNonLastLifeTransitionsToBallLost() {
        GameState state = new GameState(3);
        state.loseLife();
        assertEquals(GameState.Phase.BALL_LOST, state.getPhase());
    }

    @Test
    void addingScoreAccumulates() {
        GameState state = new GameState(3);
        state.addScore(40);
        state.addScore(60);
        assertEquals(100, state.getScore());
    }

    @Test
    void nextLevelIncrementsLevelAndResetsPhaseToWaiting() {
        GameState state = new GameState(3);
        state.nextLevel();
        assertEquals(2, state.getLevel());
        assertEquals(GameState.Phase.WAITING, state.getPhase());
    }
}
