package de.oose.breakout.domain;

/**
 * Tracks mutable game-session state: score, remaining lives, current level,
 * and the game phase.
 */
public class GameState {

    /**
     * Lifecycle phase of the current game session.
     */
    public enum Phase {
        /** Ball is sitting on the paddle, waiting for the player to launch. */
        WAITING,
        /** Ball is in play. */
        PLAYING,
        /** Ball left the bottom of the board; awaiting the next launch. */
        BALL_LOST,
        /** All lives have been used; the session is over. */
        GAME_OVER,
        /** All bricks have been cleared; the player advances to the next level. */
        LEVEL_COMPLETE
    }

    private int score;
    private int lives;
    private Phase phase;
    private int level;

    /**
     * Creates a new game state ready for the first level.
     *
     * @param lives number of lives the player starts with
     */
    public GameState(int lives) {
        this.lives = lives;
        this.phase = Phase.WAITING;
        this.score = 0;
        this.level = 1;
    }

    /** Returns the current score. */
    public int getScore() { return score; }

    /** Returns the number of lives remaining. */
    public int getLives() { return lives; }

    /** Returns the current game phase. */
    public Phase getPhase() { return phase; }

    /** Returns the current level number (starts at 1). */
    public int getLevel() { return level; }

    /**
     * Adds points to the score.
     *
     * @param points non-negative point value to add
     */
    public void addScore(int points) { score += points; }

    /**
     * Decrements the life count and transitions to {@link Phase#BALL_LOST} or
     * {@link Phase#GAME_OVER} when no lives remain.
     */
    public void loseLife() {
        lives--;
        phase = (lives <= 0) ? Phase.GAME_OVER : Phase.BALL_LOST;
    }

    /**
     * Forces the game into the given phase.
     *
     * @param phase the target phase
     */
    public void setPhase(Phase phase) { this.phase = phase; }

    /**
     * Increments the level counter and resets the phase to {@link Phase#WAITING}
     * so the player relaunches the ball.
     */
    public void nextLevel() {
        level++;
        phase = Phase.WAITING;
    }
}
