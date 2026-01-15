import java.awt.*;
import java.util.List;

public class SharkNpc {
    private List<Point> path;
    private int currentTargetIndex = 0;
    private Rectangle rect;
    private double x, y;   // Use doubles for smooth movement
    private int speed;

    public SharkNpc(List<Point> path, int width, int height, int speed) {
        this.path = path;
        this.speed = speed;
        Point start = path.get(0);
        this.x = start.x;
        this.y = start.y;
        this.rect = new Rectangle(start.x, start.y, width, height);
    }

    public Rectangle getRect() {
        return rect;
    }

    public void update() {
        if (path.size() < 2) return;

        Point target = path.get(currentTargetIndex);
        double dx = target.x - x;
        double dy = target.y - y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance == 0) {
            currentTargetIndex = (currentTargetIndex + 1) % path.size();
            return;
        }

        // Normalize direction
        double dirX = dx / distance;
        double dirY = dy / distance;

        // Move towards the target by speed, but don't overshoot
        double moveX = dirX * speed;
        double moveY = dirY * speed;

        if (distance <= speed) {
            // Snap to target and advance path index
            x = target.x;
            y = target.y;
            currentTargetIndex = (currentTargetIndex + 1) % path.size();
        } else {
            x += moveX;
            y += moveY;
        }

        // Update rectangle position (rounded to int)
        rect.x = (int) Math.round(x);
        rect.y = (int) Math.round(y);
    }
}