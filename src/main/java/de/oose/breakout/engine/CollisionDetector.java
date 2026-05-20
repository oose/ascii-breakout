package de.oose.breakout.engine;

import de.oose.breakout.domain.Ball;
import de.oose.breakout.domain.Brick;
import de.oose.breakout.domain.Paddle;

import java.util.List;

public class CollisionDetector {

    public CollisionResult detect(Ball ball, Paddle paddle,
                                  List<Brick> activeBricks,
                                  int boardWidth, int boardHeight) {
        double x = ball.getPosition().x();
        double y = ball.getPosition().y();
        double dx = ball.getVelocity().dx();
        double dy = ball.getVelocity().dy();
        double nx = x + dx;
        double ny = y + dy;

        if (Math.min(x, nx) <= 0 && dx < 0) return CollisionResult.wallLeft();
        if (Math.max(x, nx) >= boardWidth - 1 && dx > 0) return CollisionResult.wallRight();
        if (Math.min(y, ny) <= 0 && dy < 0) return CollisionResult.wallTop();
        if (Math.max(y, ny) >= boardHeight - 1 && dy > 0) return CollisionResult.bottom();

        if (dy > 0 && crossesRow(y, ny, paddle.getY())) {
            double xp = xAtRow(x, dx, dy, paddle.getY(), y);
            if (xp >= paddle.getX() && xp < paddle.getX() + paddle.getWidth()) {
                return CollisionResult.paddle();
            }
        }

        Brick firstBrick = null;
        double firstDist = Double.MAX_VALUE;
        for (Brick brick : activeBricks) {
            if (crossesRow(y, ny, brick.getY())) {
                double xb = xAtRow(x, dx, dy, brick.getY(), y);
                if (xb >= brick.getX() && xb < brick.getX() + brick.getWidth()) {
                    double dist = Math.abs(brick.getY() - y);
                    if (dist < firstDist) {
                        firstDist = dist;
                        firstBrick = brick;
                    }
                }
            }
        }
        if (firstBrick != null) return CollisionResult.brick(firstBrick);

        return CollisionResult.none();
    }

    private boolean crossesRow(double y, double ny, int row) {
        return Math.min(y, ny) <= row && row <= Math.max(y, ny);
    }

    private double xAtRow(double x, double dx, double dy, int row, double currentY) {
        if (dy == 0) return x;
        return x + (row - currentY) / dy * dx;
    }
}
