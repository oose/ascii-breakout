package de.oose.breakout.domain;

/**
 * Color tiers for bricks, ordered from lowest to highest point value.
 * The render character is the first letter of each constant name.
 */
public enum BrickColor {
    /** 20 points per hit. Rendered as {@code Y}. */
    YELLOW(20),
    /** 40 points per hit. Rendered as {@code G}. */
    GREEN(40),
    /** 60 points per hit. Rendered as {@code B}. */
    BLUE(60),
    /** 80 points per hit. Rendered as {@code R}. */
    RED(80),
    /** 100 points per hit. Rendered as {@code G}. */
    GOLD(100);

    private final int points;

    BrickColor(int points) {
        this.points = points;
    }

    /** Returns the score awarded when a brick of this color is destroyed. */
    public int getPoints() { return points; }

    /** Returns the single character used to render bricks of this color. */
    public char toChar() { return name().charAt(0); }
}
