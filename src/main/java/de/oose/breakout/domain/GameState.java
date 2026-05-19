package de.oose.breakout.domain;

public class GameState {

    public enum Phase {
        WAITING,
        PLAYING,
        BALL_LOST,
        GAME_OVER,
        LEVEL_COMPLETE
    }

    private int score;
    private int lives;
    private Phase phase;
    private int level;

    public GameState(int lives) {
        this.lives = lives;
        this.phase = Phase.WAITING;
        this.score = 0;
        this.level = 1;
    }

    public int getScore() { return score; }
    public int getLives() { return lives; }
    public Phase getPhase() { return phase; }
    public int getLevel() { return level; }

    public void addScore(int points) { score += points; }

    public void loseLife() {
        lives--;
        phase = (lives <= 0) ? Phase.GAME_OVER : Phase.BALL_LOST;
    }

    public void setPhase(Phase phase) { this.phase = phase; }

    public void nextLevel() {
        level++;
        phase = Phase.WAITING;
    }
}
