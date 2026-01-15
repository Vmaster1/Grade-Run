import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import java.util.List;
import java.awt.Point;

public class GameScreen extends JPanel implements ActionListener, KeyListener, MouseListener {

    private Timer gameTimer;
    private int timeLeft = 60;
    private int tickCount = 0; //Tracks time through 30ms intervals

    private Rectangle player;
    private Image playerImage;
    private final int playerSize = 30;
    private ArrayList<Rectangle> mazeWalls;
    private Image wallImage;
    private Rectangle goal;
    private ArrayList<SharkBots> sharks;
    private Image sharkImage;
    private ArrayList<FakeGoal> fakeGoals;
    private Image background;
    private boolean isPhasing = false;
    private ArrayList<PowerUp> powerUps;
    private Image phaseCoinImage;
    private Image playerImageAlt;
    private boolean usingAltImage = false;
    private boolean speedUp = false;
    private Image speedCoinImage;
    private int currentLevel = 1;
    private ArrayList<SwitchTile> switchTiles;
    private Map<SwitchTile, Rectangle> switchToWallMap;
    private ArrayList<SharkNpc> sharkNpcs;
    private Image finishImage;

    public GameScreen(MainFrame frame) {
        //Sets up mouse and keyboard listeners
        addMouseListener(this);
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);

        //Load background image
        background = new ImageIcon("Background.png").getImage();

        //Initialize player
        player = new Rectangle(30, 30, playerSize, playerSize);
        playerImage = new ImageIcon("Player.png").getImage();
        playerImageAlt = new ImageIcon("markEnemy.png").getImage();
        finishImage = new ImageIcon("FinishImage.png").getImage();

        //Start game loop
        gameTimer = new Timer(30, this); //30ms intervals
        gameTimer.start();

        setupLevel(currentLevel); //Start with level 1

    }

    private void setupLevel(int level) {
        player = new Rectangle(30, 30, playerSize, playerSize); //resets player
        mazeWalls = new ArrayList<>();
        sharks = new ArrayList<>();
        powerUps = new ArrayList<>();
        fakeGoals = new ArrayList<>();
        sharkNpcs = new ArrayList<>();

        //600x800 border
        mazeWalls.add(new Rectangle(0, 0, 10, 600));
        mazeWalls.add(new Rectangle(790, 0, 10, 600));
        mazeWalls.add(new Rectangle(0, 0, 800, 10));
        mazeWalls.add(new Rectangle(0, 590, 800, 10));

        switchTiles = new ArrayList<>();
        switchToWallMap = new HashMap<>();

        if (level == 1) {
            goal = new Rectangle(740, 540, 30, 30);
            //goal = new Rectangle(50, 50, 30, 30);

            //Fake goals
            fakeGoals = new ArrayList<>();
            Image ending = new ImageIcon("FakeEnding.png").getImage();

            fakeGoals.add(new FakeGoal(450, 540, 30, 30, ending));
            fakeGoals.add(new FakeGoal(640, 540, 40, 30, ending));
            fakeGoals.add(new FakeGoal(540, 540, 40, 30, ending));

            //Powerup setup
            powerUps = new ArrayList<>();
            phaseCoinImage = new ImageIcon("PhaseCoin.png").getImage();
            spawnRandomPhaseCoin();
            speedCoinImage = new ImageIcon("SpeedUpCoin.png").getImage();
            spawnRandomSpeedCoin();

            //Wall setup
            mazeWalls = new ArrayList<>();
            wallImage = new ImageIcon("Wall.png").getImage();

            //600x800 border
            mazeWalls.add(new Rectangle(0, 0, 10, 600));
            mazeWalls.add(new Rectangle(790, 0, 10, 600));
            mazeWalls.add(new Rectangle(0, 0, 800, 10));
            mazeWalls.add(new Rectangle(0, 590, 800, 10));

            //Maze 1 walls
            mazeWalls.add(new Rectangle(100, 0, 20, 300));
            mazeWalls.add(new Rectangle(600, 150, 20, 450));
            mazeWalls.add(new Rectangle(700, 80, 20, 520));
            mazeWalls.add(new Rectangle(100, 300, 20, 50));
            mazeWalls.add(new Rectangle(200, 370, 20, 50));
            mazeWalls.add(new Rectangle(300, 150, 20, 200));
            mazeWalls.add(new Rectangle(400, 370, 20, 40));
            mazeWalls.add(new Rectangle(500, 300, 20, 50));
            mazeWalls.add(new Rectangle(500, 500, 20, 100));
            mazeWalls.add(new Rectangle(200, 80, 20, 170));

            mazeWalls.add(new Rectangle(100, 300, 400, 20));
            mazeWalls.add(new Rectangle(100, 400, 500, 20));
            mazeWalls.add(new Rectangle(100, 500, 400, 20));
            mazeWalls.add(new Rectangle(350, 150, 250, 20));
            mazeWalls.add(new Rectangle(210, 80, 490, 20));


            //Creates the F mark shark objects (I didn't change it from shark to F mark because I enjoy using the name "shark")
            sharks = new ArrayList<>();
            sharks.add(new SharkBots(740, 540, 30, 30, 4, 0));
            sharks.add(new SharkBots(300, 350, 20, 20, -10, 0));
            sharks.add(new SharkBots(140, 0, 30, 30, 0, 5));
            sharks.add(new SharkBots(440, 560, 30, 30, 0, 5));
            sharks.add(new SharkBots(200, 450, 20, 20, 5, 0));
            sharks.add(new SharkBots(200, 110, 30, 30, 5, 0));
            sharks.add(new SharkBots(350, 200, 220, 70, 0, 0));

            sharkImage = new ImageIcon("markEnemy.png").getImage();
            setPreferredSize(new Dimension(800, 600));

        } else if (level == 2) {
            wallImage = new ImageIcon("Wall.png").getImage();
            sharkImage = new ImageIcon("markEnemy.png").getImage();

            goal = new Rectangle(40, 550, 30, 30);

            //Fake goals
            fakeGoals = new ArrayList<>();
            Image ending = new ImageIcon("SecondFakeEnding.png").getImage();

            fakeGoals.add(new FakeGoal(660, 460, 30, 30, ending));
            fakeGoals.add(new FakeGoal(430, 460, 30, 30, ending));
            fakeGoals.add(new FakeGoal(230, 230, 30, 30, ending));

            List<Point> npcPath1 = Arrays.asList(
                    new Point(35, 200),
                    new Point(35, 35),
                    new Point(735, 35),
                    new Point(735, 535),
                    new Point(340, 535),
                    new Point(340, 230),
                    new Point(600, 230),
                    new Point(240, 230),
                    new Point(240, 525),
                    new Point(140, 525),
                    new Point(140, 140),
                    new Point(600, 140),
                    new Point(35, 140),
                    new Point(35, 500)
            );

            // Add EnemyNpc following the path
            sharkNpcs.add(new SharkNpc(npcPath1, 40, 40, 3));

            // Initialize switch tiles and map
            switchTiles = new ArrayList<>();
            switchToWallMap = new HashMap<>();

            //x
            mazeWalls.add(new Rectangle(100, 200, 20, 400));
            mazeWalls.add(new Rectangle(200, 200, 20, 300));
            mazeWalls.add(new Rectangle(300, 300, 20, 300));
            mazeWalls.add(new Rectangle(400, 300, 20, 200));
            mazeWalls.add(new Rectangle(700, 100, 20, 420));

            //y
            mazeWalls.add(new Rectangle(0, 100, 700, 20));
            mazeWalls.add(new Rectangle(200, 200, 500, 20));
            mazeWalls.add(new Rectangle(400, 500, 300, 20));

            // Initialize switch tiles and map
            switchTiles = new ArrayList<>();
            switchToWallMap = new HashMap<>();

            // Create a wall to remove and add it to maze
            Rectangle wall1 = new Rectangle(700, 500, 100, 20); // example wall
            Rectangle wall2 = new Rectangle(300, 200, 20, 100); // example wall
            Rectangle wall3 = new Rectangle(200, 100, 20, 100); // example wall
            Rectangle wall4 = new Rectangle(100, 100, 20, 100); // example wall

            mazeWalls.add(wall1);
            mazeWalls.add(wall2);
            mazeWalls.add(wall3);
            mazeWalls.add(wall4);

            // Create the switch and link it to the wall
            SwitchTile s1 = new SwitchTile(740, 100, Arrays.asList(wall1), finishImage);
            SwitchTile s2 = new SwitchTile(660, 230, Arrays.asList(wall2), finishImage);
            SwitchTile s3 = new SwitchTile(145, 150, Arrays.asList(wall3), finishImage);
            SwitchTile s4 = new SwitchTile(660, 145, Arrays.asList(wall4), finishImage);

            switchTiles.add(s1);
            switchTiles.add(s2);
            switchTiles.add(s3);
            switchTiles.add(s4);

            switchToWallMap.put(s1, wall1);
            switchToWallMap.put(s2, wall2);
            switchToWallMap.put(s3, wall3);
            switchToWallMap.put(s4, wall4);

            spawnRandomSpeedCoin();
            spawnRandomSpeedCoin();
            spawnRandomSpeedCoin();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //Draw background
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);

        //Draw timer
        g.setColor(new Color(255, 165, 0)); // orange
        g.setFont(new Font("Arial", Font.BOLD, 24));
        String timeText = "Time: " + timeLeft + "s";
        int textWidth = g.getFontMetrics().stringWidth(timeText);
        g.drawString(timeText, getWidth() - textWidth - 20, 30);

        //Draw goal
        g.drawImage(finishImage, goal.x, goal.y, goal.width, goal.height, this);

        //Draw player
        Image currentImage = usingAltImage ? playerImageAlt : playerImage;
        g.drawImage(currentImage, player.x, player.y, player.width, player.height, this);

        //Draw sharks
        g.setColor(Color.RED);
        for (SharkBots bot : sharks) {
            Rectangle r = bot.getRect();
            g.drawImage(sharkImage, r.x, r.y, r.width, r.height, this);
        }

        //Draw maze walls
        for (Rectangle wall : mazeWalls) {
            g.drawImage(wallImage, wall.x, wall.y, wall.width, wall.height, this);
        }


        //Draw fake goals
        for (FakeGoal fg : fakeGoals) {
            Rectangle r = fg.getRect();
            g.drawImage(finishImage, r.x, r.y, r.width, r.height, this);
            if(fg.isActivated()){
                fg.draw(g);
            }
        }

        //Draw powerups
        for (PowerUp pu : powerUps) {
            Rectangle r = pu.getRect();
            g.drawImage(pu.getImage(), r.x, r.y, r.width, r.height, this);
        }

        // Draw switch tiles
        if (switchTiles != null) {
            for (SwitchTile s : switchTiles) {
                s.draw(g);
            }
        }

        for (SharkNpc npc : sharkNpcs) {
            Rectangle r = npc.getRect();
            g.drawImage(sharkImage, r.x, r.y, r.width, r.height, this);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) { //Decreases the time per second

        tickCount++;
        if (tickCount % 33 == 0) {
            timeLeft--;
        }

        for (int i = 0; i < powerUps.size(); i++) { //Checks for collecting powerups
            PowerUp pu = powerUps.get(i);
            if (player.intersects(pu.getRect())) {
                pu.applyEffect(this); //Apply powerup
                powerUps.remove(i); //Remove powerup from screen
                break;
            }
        }

        for (SharkBots bot : sharks) { //Move sharks and check for collision
            bot.move(getWidth(), getHeight());
            if (player.intersects(bot.getRect()) && !isPhasing) {
                gameTimer.stop();
                JOptionPane.showMessageDialog(this, "Your grades went down too much! Game over.");
                ((MainFrame) SwingUtilities.getWindowAncestor(this)).endGame(0);
                return;
            }
        }

        for (FakeGoal fg : fakeGoals) { //Check for collision with fake goals
            if (player.intersects(fg.getRect())) {
                if (Math.random() < 0.9) {  //10% chance to teleport
                    resetPlayerPosition();
                    fg.activate();
                } else {
                    gameTimer.stop();
                    Image ending = fg.getEndingImage();
                    MainFrame frame = (MainFrame) SwingUtilities.getWindowAncestor(this);
                    frame.showFakeGoalScreen(ending);
                    return;  //stop further processing after fake goal
                }
                break;  //exit loop after handling collision
            }
        }

        if (player.intersects(goal)) { //Check for reaching the real goal
            currentLevel++;

            if (currentLevel <= 2) {
                timeLeft += 60; //Give 60 extra seconds
                setupLevel(currentLevel); // Load new level
            } else {
                gameTimer.stop();
                int score = timeLeft;
                JOptionPane.showMessageDialog(this, "You beat all levels!");
                ((MainFrame) SwingUtilities.getWindowAncestor(this)).endGame(score);
            }

            return;
        }

        for (SharkNpc npc : sharkNpcs) {

            if (player.intersects(npc.getRect()) && !isPhasing) {
                gameTimer.stop();
                JOptionPane.showMessageDialog(this, "Your grades went down too much! Game over.");
                ((MainFrame) SwingUtilities.getWindowAncestor(this)).endGame(0);
                return;
            }
        }

        if (timeLeft <= 0) { //Check if time is up
            gameTimer.stop();
            JOptionPane.showMessageDialog(this, "Time's up! Game over.");
            ((MainFrame) SwingUtilities.getWindowAncestor(this)).endGame(0);
            return;
        }

        //Check for switch tile activation
        if (switchTiles != null) {
            for (int i = 0; i < switchTiles.size(); i++) {
                SwitchTile s = switchTiles.get(i);
                s.checkActivation(player);
                if (s.isActivated()) {
                    Rectangle wall = switchToWallMap.get(s);
                    mazeWalls.remove(wall);
                }
            }
        }

        //Update EnemyNpc positions
        for (SharkNpc npc : sharkNpcs) {
            npc.update();
        }

        //Repaint the screen to show updated positions
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int dx = 0, dy = 0;

        int speed;
        if (speedUp) {
            speed = 15; //speed with powerup
        } else {
            speed = 10; //original speed
        }

        if (e.getKeyCode() == KeyEvent.VK_UP) dy = -speed;
        if (e.getKeyCode() == KeyEvent.VK_DOWN) dy = speed;
        if (e.getKeyCode() == KeyEvent.VK_LEFT) dx = -speed;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) dx = speed;


        //Check for wall collision before moving
        Rectangle nextPos = new Rectangle(player.x + dx, player.y + dy, player.width, player.height);
        boolean hitWall = false;
        for (Rectangle wall : mazeWalls) {
            if (nextPos.intersects(wall)) {
                hitWall = true;
                break;
            }
        }

        //Move player if no collision
        if (!hitWall) {
            player = nextPos;
            repaint();
        }
    }

    //empty methods that fulfil the requirements of the implementing in the main class
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow(); //Request keyboard focus
    }

    public void setPhasing(boolean phasing) {
        isPhasing = phasing; //Used to toggle immunity to the "shark bots"
    }

    private void spawnRandomPhaseCoin() {
        int x = 50 + (int)(Math.random() * 700);
        int y = 50 + (int)(Math.random() * 500);
        powerUps.add(new PhaseCoin(x, y, 20, phaseCoinImage));
    }

    public void setSpeedUp(boolean speeding) {
        speedUp = speeding; //Speeds up the player
    }

    private void spawnRandomSpeedCoin() {
        int x = 50 + (int)(Math.random() * 700);
        int y = 50 + (int)(Math.random() * 500);
        powerUps.add(new SpeedCoin(x, y, 20, speedCoinImage));
    }

    private void resetPlayerPosition() {
        // Adjust these coordinates to match your actual level start positions
        if (currentLevel == 1) {
            player.setLocation(40, 40);
        } else if (currentLevel == 2) {
            player.setLocation(40, 40);
        } else if (currentLevel == 3) {
            player.setLocation(40, 40);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        //Toggle player image when clicked
        Point click = e.getPoint();
        if (player.contains(click)) {
            usingAltImage = !usingAltImage; // Toggle image
            repaint();
        }
    }

    //Empty methods that fulfil the requirements of the implementing in the main class
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

}