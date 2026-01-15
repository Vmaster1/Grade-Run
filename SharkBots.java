import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SharkBots {
    private Rectangle rect; //Represents the shark's position and size
    private int dx, dy; //Speed and direction for x and y movement

    public SharkBots(int x, int y, int width, int height, int dx, int dy) {
        rect = new Rectangle(x, y, width, height); //Create rectangle at position (x, y) with given size
        this.dx = dx; //Horizontal speed
        this.dy = dy; //Vertical speed
    }

    public void move(int panelWidth, int panelHeight) {
        rect.x += dx; //Move horizontally
        rect.y += dy; //Move vertically

        //Bounce horizontally if hitting left or right wall
        if (rect.x <= 0 || rect.x + rect.width >= panelWidth) {
            dx = -dx; //Reverse horizontal direction
        }

        // Bounce vertically
        if (rect.y <= 0 || rect.y + rect.height >= panelHeight) {
            dy = -dy; //Reverse vertical direction
        }
    }

    public Rectangle getRect() {
        return rect; //Return current position and size
    }
}