import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout; //Used to switch between different screens
    private JPanel cardPanel; //Holds all the different screens (cards)

    public MainFrame() {
        setTitle("Grade Run");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 385); //Initial size (can be adjusted by GameScreen)
        setLocationRelativeTo(null); //Center on screen

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        StartScreen startScreen = new StartScreen(this); //Create the start screen

        cardPanel.add(startScreen, "Start");

        setContentPane(cardPanel); //Set the card panel as the main content
        pack(); //Adjusts window to fit preferred sizes
        setLocationRelativeTo(null); //Center again after packing
        setVisible(true); //Show the window
        setResizable(true); //Allow resizing
    }

    public void startNewGame() {
        //Remove old GameScreen, if there is any old screen
        for (Component comp : cardPanel.getComponents()) {
            if (comp instanceof GameScreen) {
                cardPanel.remove(comp);
                break;
            }
        }

        //Create and add the new GameScreen
        GameScreen newGameScreen = new GameScreen(this);
        cardPanel.add(newGameScreen, "Game");

        //Show it
        cardLayout.show(cardPanel, "Game");

        //Resize to fit new screen
        pack();
        setLocationRelativeTo(null);

        //Focus to capture key events
        newGameScreen.requestFocusInWindow();
    }

    public void endGame(int score) {
        //Remove old EndScreen if present
        for (Component comp : cardPanel.getComponents()) {
            if (comp instanceof EndScreen) {
                cardPanel.remove(comp);
                break;
            }
        }
        //Create and show new EndScreen
        EndScreen endScreen = new EndScreen(this, score);
        cardPanel.add(endScreen, "End");
        cardLayout.show(cardPanel, "End");
    }

    private String playerName; //Stores the player's name

    public void setPlayerName(String name) {
        this.playerName = name;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void switchTo(String screenName) {
        cardLayout.show(cardPanel, screenName);
        //Force focus to GameScreen for key input
        if (screenName.equals("Game")) {
            Component gameComponent = cardPanel.getComponent(1); // index 1 = GameScreen
            if (gameComponent instanceof GameScreen gs) {
                gs.requestFocusInWindow();
            }
        }
    }

    public void showFakeGoalScreen(Image background) {
        //Remove old FakeGoalEndScreen if present
        for (Component comp : cardPanel.getComponents()) {
            if (comp instanceof FakeGoalEndScreen) {
                cardPanel.remove(comp);
                break;
            }
        }
        //Create and show new FakeGoalEndScreen
        FakeGoalEndScreen fakeScreen = new FakeGoalEndScreen(background, this);
        cardPanel.add(fakeScreen, "FakeEnd");
        cardLayout.show(cardPanel, "FakeEnd");

        pack();
        setLocationRelativeTo(null);
    }

    public void showStartScreen() {
        getContentPane().removeAll(); //Remove everything currently displayed
        getContentPane().add(new StartScreen(this)); //Add new StartScreen
        revalidate(); //Refresh layout
        repaint(); //Redraw window
    }
}