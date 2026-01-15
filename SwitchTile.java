import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.awt.*;

public class SwitchTile {
    private int x, y;
    private boolean activated = false;
    private List<Rectangle> linkedWalls;
    private Image image;

    public SwitchTile(int x, int y, List<Rectangle> linkedWalls, Image image) {
        this.x = x;
        this.y = y;
        this.linkedWalls = linkedWalls;
        this.image = image;
    }

    public void checkActivation(Rectangle playerBounds) {
        if (playerBounds.intersects(getBounds())) {
            activated = true;
        }
    }

    public boolean isActivated() {
        return activated;
    }

    public List<Rectangle> getLinkedWalls() {
        return linkedWalls;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 30, 30);
    }

    public void draw(Graphics g) {
            if (activated) {
                g.setColor(Color.RED);
                g.fillRect(x, y, 30, 30);
            } else if (image != null) {
                g.drawImage(image, x, y, 30, 30, null);
            } else {
                g.setColor(Color.GREEN);
                g.fillRect(x, y, 30, 30);
            }
        }
}
