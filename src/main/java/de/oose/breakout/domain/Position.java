package de.oose.breakout.domain;

import java.util.Objects;

/**
 * Immutable 2-D coordinate in the board's coordinate system (origin top-left,
 * x increases right, y increases downward).
 */
public final class Position {

    private final double x;
    private final double y;

    /**
     * Creates a position at ({@code x}, {@code y}).
     *
     * @param x horizontal coordinate (0 = left edge)
     * @param y vertical coordinate (0 = top edge)
     */
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /** Returns the horizontal coordinate. */
    public double x() { return x; }

    /** Returns the vertical coordinate. */
    public double y() { return y; }

    /**
     * Returns a new {@code Position} shifted by the given velocity vector,
     * leaving this instance unchanged.
     *
     * @param v the velocity to add
     * @return the translated position
     */
    public Position translate(Velocity v) {
        return new Position(x + v.dx(), y + v.dy());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position p)) return false;
        return Double.compare(p.x, x) == 0 && Double.compare(p.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Position(" + x + ", " + y + ")";
    }
}
