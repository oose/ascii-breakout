package de.oose.breakout.domain;

public enum BrickColor {
    YELLOW(20),
    GREEN(40),
    BLUE(60),
    RED(80),
    GOLD(100);

    private final int points;

    BrickColor(int points) {
        this.points = points;
    }

    public int getPoints() { return points; }

    public char toChar() { return name().charAt(0); }
}
