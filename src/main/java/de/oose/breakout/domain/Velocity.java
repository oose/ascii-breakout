package de.oose.breakout.domain;

import java.util.Objects;

public final class Velocity {

    private final double dx;
    private final double dy;

    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public double dx() { return dx; }
    public double dy() { return dy; }

    public Velocity reflectX() { throw new UnsupportedOperationException("not implemented yet"); }
    public Velocity reflectY() { throw new UnsupportedOperationException("not implemented yet"); }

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
