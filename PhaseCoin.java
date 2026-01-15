import java.awt.*;
import javax.swing.Timer;

public class PhaseCoin extends PowerUp {

    public PhaseCoin(int x, int y, int size, Image image) {
        super(x, y, size, size, image); //Call the constructor of PowerUp with square size and image
    }

    @Override
    public void applyEffect(GameScreen game) {
        game.setPhasing(true); //Enable phasing so player can go through sharks

        new Timer(5000, e -> game.setPhasing(false)).start(); //Set timer to turn off phasing after 5 seconds
    }
}