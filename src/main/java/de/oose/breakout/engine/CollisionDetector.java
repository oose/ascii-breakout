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

        if (x <= 0 && dx < 0) return CollisionResult.wallLeft();
        if (x >= boardWidth - 1 && dx > 0) return CollisionResult.wallRight();
        if (y <= 0 && dy < 0) return CollisionResult.wallTop();
        if (y >= boardHeight - 1 && dy > 0) return CollisionResult.bottom();

        if (dy > 0 && (int) y == paddle.getY()
                && (int) x >= paddle.getX() && (int) x <= paddle.getRightEdge()) {
            return CollisionResult.paddle();
        }

        for (Brick brick : activeBricks) {
            if ((int) y == brick.getY()
                    && (int) x >= brick.getX()
                    && (int) x <= brick.getX() + brick.getWidth() - 1) {
                return CollisionResult.brick(brick);
            }
        }

        return CollisionResult.none();
    }
}
