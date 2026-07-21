package com.guessgame.ui;

import com.guessgame.model.Difficulty;

import javax.swing.*;
import java.awt.*;

/**
 * Hosts two screens via CardLayout: pick a difficulty, then play.
 * A persistent score-history list on the right is always visible,
 * covering the "Score tracking across multiple rounds" requirement.
 */
public class MainFrame extends JFrame {

    private static final Color NAVY = new Color(26, 35, 70);
    private static final Color LIGHT_BG = new Color(240, 244, 255);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);

    private final DifficultyPanel difficultyPanel;
    private final GamePanel gamePanel;

    private final DefaultListModel<String> historyModel = new DefaultListModel<>();
    private int roundNumber = 0;

    public MainFrame() {
        super("Number Guessing Game");

        difficultyPanel = new DifficultyPanel(this);
        gamePanel = new GamePanel(this);

        cardPanel.add(difficultyPanel, "difficulty");
        cardPanel.add(gamePanel, "game");

        JPanel root = new JPanel(new BorderLayout());
        root.add(cardPanel, BorderLayout.CENTER);
        root.add(buildHistoryPanel(), BorderLayout.EAST);
        setContentPane(root);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);
    }

    private JPanel buildHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(LIGHT_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 16, 20, 20));
        panel.setPreferredSize(new Dimension(260, 0));

        JLabel title = new JLabel("\uD83C\uDFC6 Score History");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(NAVY);
        panel.add(title, BorderLayout.NORTH);

        JList<String> historyList = new JList<>(historyModel);
        historyList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        historyList.setFixedCellHeight(28);
        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /** Called by GamePanel whenever a round finishes (won or lost). */
    public void addHistoryEntry(boolean won, int attemptsUsed, int secretNumber, Difficulty difficulty) {
        roundNumber++;
        String entry = won
                ? String.format("Round %d - guessed in %d attempts (%s)", roundNumber, attemptsUsed, difficulty.getLabel())
                : String.format("Round %d - Lost, number was %d (%s)", roundNumber, secretNumber, difficulty.getLabel());
        historyModel.addElement(entry);
    }

    public void showDifficultyScreen() {
        cardLayout.show(cardPanel, "difficulty");
    }

    public void startGame(Difficulty difficulty) {
        gamePanel.startRound(difficulty);
        cardLayout.show(cardPanel, "game");
    }
}
