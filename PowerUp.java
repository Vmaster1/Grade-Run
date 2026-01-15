import java.awt.*;

public abstract class PowerUp {
    protected Rectangle rect; //Represents the position and size of the powerup
    protected Image image; //Image used to draw the powerup

    public PowerUp(int x, int y, int width, int height, Image image) {
        rect = new Rectangle(x, y, width, height); //Initialize rectangle with position and size
        this.image = image; //Set the image
    }

    public Rectangle getRect() {
        return rect; //Return the rectangle (for collision or drawing)
    }

    public Image getImage() {
        return image; //Return the image to display
    }

    public abstract void applyEffect(GameScreen game); //Each subclass must define what happens when collected
}