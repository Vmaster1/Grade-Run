import java.awt.*;

public class FakeGoal {
    private Rectangle rect;
    private int x, y;
    private boolean activated = false;
    private Image image;
    private Image endingImage;

    public FakeGoal(int x, int y, int width, int height, Image endingImage) {
        this.x = x;
        this.y = y;
        this.rect = new Rectangle(x, y, width, height);
        this.endingImage = endingImage;
    }

    public Rectangle getRect() {
        return rect;
    }

    public Image getEndingImage() {
        return endingImage;
    }

    public boolean isActivated() {
        return activated;
    }

    public void activate() {
        activated = true;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void draw(Graphics g) {
        if (activated) {
            g.setColor(Color.RED);
            g.fillRect(x, y, 30, 30);  // draw red tile if activated
        } else if (image != null) {
            g.drawImage(image, x, y, 30, 30, null);  // draw image if available
        } else {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, 30, 30);  // fallback to green box
        }
    }
}