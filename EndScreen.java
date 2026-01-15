import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.awt.*;
import javax.swing.*;

public class EndScreen extends JPanel {

    private Image image;

    public EndScreen(MainFrame frame, int score) {
        //setBackground(Color.BLACK);
        this.image = new ImageIcon("Background.png").getImage();
        setLayout(new BorderLayout());

        String name = frame.getPlayerName(); //Get the player's name from the main frame
        saveScore(name, score); //Save the player's score to file

        //Game Over title
        JLabel titleLabel = new JLabel("\nGame Over! Score saved.", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(new Color(255, 165, 0));
        add(titleLabel, BorderLayout.NORTH);

        //Player name and score display
        JLabel infoLabel = new JLabel("Player: " + name + ",\t\t\tScore: " + score, SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        infoLabel.setForeground(new Color(255, 165, 0)); // orange);
        add(infoLabel, BorderLayout.CENTER);

        //Back to Main Menu button
        JButton backToMenuBtn = new JButton("Back to Main Menu");
        backToMenuBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        backToMenuBtn.addActionListener(e -> frame.switchTo("Start"));
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backToMenuBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }

    //Save the player's score to the GameScores.txt file
    private void saveScore(String name, int score) {
        String line = name + "," + score + System.lineSeparator();
        try {
            Files.write(Paths.get("GameScores.txt"), line.getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}