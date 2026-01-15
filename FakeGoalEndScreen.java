import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.*;

public class FakeGoalEndScreen extends JPanel {
    private Image background;

    public FakeGoalEndScreen(Image background, MainFrame frame) {
        this.background = background;
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // Save score as 0
        saveScore(frame.getPlayerName(), 0);

        String name = frame.getPlayerName();
        int score = 0;
        saveScore(name, score);

// Title
        JLabel messageLabel = new JLabel("You Got Tricked!", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 36));
        messageLabel.setForeground(Color.RED);
        add(messageLabel, BorderLayout.NORTH);

// Name and score
        JLabel infoLabel = new JLabel( "Player: " + name + ",\t\t\tScore: " + score, SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        infoLabel.setForeground(Color.WHITE);
        add(infoLabel, BorderLayout.CENTER);

        // Button to go back
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.addActionListener(e -> {
            frame.switchTo("Start");  // make sure "Start" screen exists in your card layout
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void saveScore(String name, int score) {
        String line = name + "," + score + System.lineSeparator();
        try {
            Files.write(Paths.get("GameScores.txt"), line.getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(Color.GRAY);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

