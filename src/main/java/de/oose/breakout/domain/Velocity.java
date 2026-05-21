package de.oose.breakout.domain;

import java.util.Objects;

/**
 * Immutable velocity vector. Positive {@code dy} means downward motion;
 * positive {@code dx} means rightward motion.
 */
public final class Velocity {

    private final double dx;
    private final double dy;

    /**
     * Creates a velocity with the given components.
     *
     * @param dx horizontal component (positive = right)
     * @param dy vertical component (positive = down)
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** Returns the horizontal component. */
    public double dx() { return dx; }

    /** Returns the vertical component. */
    public double dy() { return dy; }

    /**
     * Returns a new velocity with the horizontal component negated (bounce off a
     * left or right wall), leaving this instance unchanged.
     */
    public Velocity reflectX() { return new Velocity(-dx, dy); }

    /**
     * Returns a new velocity with the vertical component negated (bounce off a
     * top wall, paddle, or brick), leaving this instance unchanged.
     */
    public Velocity reflectY() { return new Velocity(dx, -dy); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Velocity v)) return false;
        return Double.compare(v.dx, dx) == 0 && Double.compare(v.dy, dy) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return "Velocity(" + dx + ", " + dy + ")";
    }
}
