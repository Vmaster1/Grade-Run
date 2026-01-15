import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.*;
import java.util.*;
import java.util.List;

public class StartScreen extends JPanel {
    public StartScreen(MainFrame frame) {
        setLayout(new BorderLayout());

        //Title label setup
        JLabel title = new JLabel("Grade Run", SwingConstants.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 30));
        add(title, BorderLayout.NORTH);

        //Start and rules button panel setup
        JPanel buttonPanel = new JPanel();
        JButton startBtn = new JButton("Start Game");
        JButton rulesBtn = new JButton("Rules");
        buttonPanel.add(startBtn);
        buttonPanel.add(rulesBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        //Leaderboard display area setup
        JTextArea leaderboardArea = new JTextArea();
        leaderboardArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        leaderboardArea.setEditable(false);
        leaderboardArea.setBackground(Color.WHITE);
        leaderboardArea.setBorder(BorderFactory.createTitledBorder(null, "Top 15 Leaderboard", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP));

        //Load top scores from file
        List<String> topScores = loadTopScores("GameScores.txt", 15);
        for (int i = 0; i < topScores.size(); i++) {
            if (i < topScores.size() - 1) {
                leaderboardArea.append((i + 1) + ". " + topScores.get(i) + "\n");
            }
            else{
                leaderboardArea.append((i + 1) + ". " + topScores.get(i) );
            }
        }

        //Add leaderboard area to center with scrolling support
        add(new JScrollPane(leaderboardArea), BorderLayout.CENTER);

        //Start game button logic
        startBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter your name:");
            if (name != null && !name.trim().isEmpty()) {
                frame.setPlayerName(name.trim());
                frame.startNewGame();  // ✅ This initializes and switches to GameScreen
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a valid name.");
            }
        });


        //Rules button logic
        rulesBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "1) Avoid the bad grades and reach the exit by landing on one of the green objects in the maze to complete the level." +
                        "\n2.) Beware of three fake exits that you may encounter, only one is the correct exit." +
                        "\n3.) You can collect brief invincibility and speedup powerups that are randomly generated somewhere in the maze." +
                        "\n4.) This powerup will give you invincibility for 5 seconds, so you better watch out for the bad grades after that."));
    }

    //Loads top N scores from file and returns them as a sorted list
    private List<String> loadTopScores(String fileName, int topN) {
        List<String> lines = new ArrayList<>();
        try {
            lines = Files.readAllLines(Paths.get(fileName));
        } catch (Exception e) {
            return List.of(); // Return empty if error
        }

        //Sort by score descending
        lines.sort((a, b) -> {
            try {
                int scoreA = Integer.parseInt(a.split(",")[1].trim());
                int scoreB = Integer.parseInt(b.split(",")[1].trim());
                return Integer.compare(scoreB, scoreA);
            } catch (Exception e) {
                return 0;
            }
        });

        //Return the top N lines
        return lines.subList(0, Math.min(topN, lines.size()));
    }
}