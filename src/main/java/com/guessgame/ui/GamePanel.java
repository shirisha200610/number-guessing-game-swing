package com.guessgame.ui;

import com.guessgame.model.Difficulty;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

/**
 * Task 2 requirements covered here:
 * - "System generates a random number in the range 1 to 100 at the start
 *   of each round" (range depends on chosen difficulty)
 * - "User is prompted to enter a guess" via JTextField
 * - "Too High! / Too Low! / Correct!" feedback
 * - "Attempt counter visible to the user throughout the game"
 * - "Maximum attempts limit ... 'You Lost!' message, revealing the number"
 * - "'Play Again' option after each round"
 */
public class GamePanel extends JPanel {

    private static final Color NAVY = new Color(26, 35, 70);
    private static final Color ORANGE = new Color(255, 138, 61);
    private static final Color TEAL = new Color(34, 180, 180);
    private static final Color RED = new Color(220, 90, 90);
    private static final Color GREEN = new Color(46, 150, 90);
    private static final Color LIGHT_BG = new Color(235, 245, 240);

    private final MainFrame mainFrame;
    private final Random random = new Random();

    private Difficulty difficulty;
    private int secretNumber;
    private int attemptsUsed;

    private final JLabel rangeLabel = new JLabel();
    private final JLabel attemptsLabel = new JLabel();
    private final JLabel feedbackLabel = new JLabel(" ");
    private final JTextField guessField = new JTextField(10);
    private final JButton guessButton = new JButton("Guess");

    private final JPanel guessInputPanel = new JPanel();
    private final JPanel roundEndPanel = new JPanel();
    private final JLabel roundEndMessageLabel = new JLabel();

    public GamePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        buildUI();
    }

    private void buildUI() {
        setLayout(new GridBagLayout());
        setBackground(LIGHT_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.gridx = 0;

        JLabel title = new JLabel("Guess the Number");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(NAVY);
        gbc.gridy = 0;
        add(title, gbc);

        rangeLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        rangeLabel.setForeground(new Color(90, 100, 130));
        gbc.gridy = 1;
        add(rangeLabel, gbc);

        attemptsLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        attemptsLabel.setForeground(NAVY);
        gbc.gridy = 2;
        gbc.insets = new Insets(14, 8, 14, 8);
        add(attemptsLabel, gbc);

        guessInputPanel.setOpaque(false);
        guessInputPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));

        guessField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessInputPanel.add(guessField);

        guessButton.setBackground(ORANGE);
        guessButton.setForeground(Color.WHITE);
        guessButton.setFont(guessButton.getFont().deriveFont(Font.BOLD));
        guessButton.setFocusPainted(false);
        guessButton.setOpaque(true);
        guessButton.setBorderPainted(false);
        guessButton.addActionListener(e -> handleGuess());
        guessInputPanel.add(guessButton);

        guessField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleGuess();
                }
            }
        });

        gbc.gridy = 3;
        gbc.insets = new Insets(10, 8, 10, 8);
        add(guessInputPanel, gbc);

        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        gbc.gridy = 4;
        gbc.insets = new Insets(14, 8, 14, 8);
        add(feedbackLabel, gbc);

        roundEndPanel.setOpaque(false);
        roundEndPanel.setLayout(new BoxLayout(roundEndPanel, BoxLayout.Y_AXIS));

        roundEndMessageLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        roundEndMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        roundEndPanel.add(roundEndMessageLabel);

        JPanel roundEndButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        roundEndButtons.setOpaque(false);
        roundEndButtons.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playAgainButton = new JButton("Play Again (Same Difficulty)");
        styleButton(playAgainButton, TEAL);
        playAgainButton.addActionListener(e -> startRound(difficulty));
        roundEndButtons.add(playAgainButton);

        JButton changeDifficultyButton = new JButton("Change Difficulty");
        styleButton(changeDifficultyButton, NAVY);
        changeDifficultyButton.addActionListener(e -> mainFrame.showDifficultyScreen());
        roundEndButtons.add(changeDifficultyButton);

        roundEndPanel.add(Box.createVerticalStrut(16));
        roundEndPanel.add(roundEndButtons);
        roundEndPanel.setVisible(false);

        gbc.gridy = 5;
        add(roundEndPanel, gbc);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(button.getFont().deriveFont(Font.BOLD, 13f));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(220, 40));
    }

    public void startRound(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.secretNumber = random.nextInt(difficulty.getMax() - difficulty.getMin() + 1) + difficulty.getMin();
        this.attemptsUsed = 0;

        rangeLabel.setText("Guess a number between " + difficulty.getMin() + " and " + difficulty.getMax()
                + "  (" + difficulty.getLabel() + ")");
        updateAttemptsLabel();
        feedbackLabel.setText(" ");
        guessField.setText("");
        guessField.setEnabled(true);
        guessButton.setEnabled(true);

        roundEndPanel.setVisible(false);
        guessInputPanel.setVisible(true);

        guessField.requestFocusInWindow();
    }

    private void updateAttemptsLabel() {
        attemptsLabel.setText("Attempt " + attemptsUsed + " of " + difficulty.getMaxAttempts());
    }

    private void handleGuess() {
        String text = guessField.getText().trim();
        int guess;

        try {
            guess = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            feedbackLabel.setForeground(ORANGE);
            feedbackLabel.setText("Please enter a valid whole number.");
            return;
        }

        if (guess < difficulty.getMin() || guess > difficulty.getMax()) {
            feedbackLabel.setForeground(ORANGE);
            feedbackLabel.setText("Enter a number between " + difficulty.getMin() + " and " + difficulty.getMax() + ".");
            return;
        }

        attemptsUsed++;
        updateAttemptsLabel();

        if (guess == secretNumber) {
            feedbackLabel.setForeground(GREEN);
            feedbackLabel.setText("Correct! You guessed it in " + attemptsUsed + " attempt"
                    + (attemptsUsed == 1 ? "" : "s") + "!");
            endRound(true);
            return;
        }

        if (attemptsUsed >= difficulty.getMaxAttempts()) {
            feedbackLabel.setForeground(RED);
            feedbackLabel.setText("Out of attempts! The number was " + secretNumber + ".");
            endRound(false);
            return;
        }

        if (guess > secretNumber) {
            feedbackLabel.setForeground(new Color(180, 90, 30));
            feedbackLabel.setText("Too High!");
        } else {
            feedbackLabel.setForeground(new Color(40, 90, 170));
            feedbackLabel.setText("Too Low!");
        }

        guessField.setText("");
        guessField.requestFocusInWindow();
    }

    private void endRound(boolean won) {
        guessField.setEnabled(false);
        guessButton.setEnabled(false);
        guessInputPanel.setVisible(false);

        roundEndMessageLabel.setForeground(won ? GREEN : RED);
        roundEndMessageLabel.setText(won
                ? "You Won!"
                : "You Lost! The number was " + secretNumber + ".");
        roundEndPanel.setVisible(true);

        mainFrame.addHistoryEntry(won, attemptsUsed, secretNumber, difficulty);
    }
}
