import java.awt.*;
import javax.swing.Timer;

public class SpeedCoin extends PowerUp {

    public SpeedCoin(int x, int y, int size, Image image) {
        super(x, y, size, size, image); // width and height both = size
    }

    @Override
    public void applyEffect(GameScreen game) {
        game.setSpeedUp(true);

        Timer timer = new Timer(5000, e -> {
            game.setSpeedUp(false);
        });
        timer.setRepeats(false); // so it only fires once
        timer.start();
    }
}