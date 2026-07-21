package com.guessgame.ui;

import com.guessgame.model.Difficulty;

import javax.swing.*;
import java.awt.*;

public class DifficultyPanel extends JPanel {

    private static final Color NAVY = new Color(26, 35, 70);
    private static final Color TEAL = new Color(34, 180, 180);
    private static final Color ORANGE = new Color(255, 138, 61);
    private static final Color RED = new Color(220, 90, 90);
    private static final Color LIGHT_BG = new Color(240, 244, 255);

    public DifficultyPanel(MainFrame mainFrame) {
        setLayout(new GridBagLayout());
        setBackground(LIGHT_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.gridx = 0;

        JLabel title = new JLabel("\uD83C\uDFAF Number Guessing Game");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(NAVY);
        gbc.gridy = 0;
        add(title, gbc);

        JLabel subtitle = new JLabel("Choose a difficulty to start");
        subtitle.setForeground(new Color(110, 120, 150));
        subtitle.setFont(subtitle.getFont().deriveFont(15f));
        gbc.gridy = 1;
        gbc.insets = new Insets(4, 8, 30, 8);
        add(subtitle, gbc);

        gbc.insets = new Insets(10, 8, 10, 8);

        JButton easyButton = new JButton("Easy   (1-50, 10 attempts)");
        styleButton(easyButton, TEAL);
        easyButton.addActionListener(e -> mainFrame.startGame(Difficulty.EASY));
        gbc.gridy = 2;
        add(easyButton, gbc);

        JButton mediumButton = new JButton("Medium   (1-100, 7 attempts)");
        styleButton(mediumButton, ORANGE);
        mediumButton.addActionListener(e -> mainFrame.startGame(Difficulty.MEDIUM));
        gbc.gridy = 3;
        add(mediumButton, gbc);

        JButton hardButton = new JButton("Hard   (1-200, 5 attempts)");
        styleButton(hardButton, RED);
        hardButton.addActionListener(e -> mainFrame.startGame(Difficulty.HARD));
        gbc.gridy = 4;
        add(hardButton, gbc);

        JButton exitButton = new JButton("Exit Game");
        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);
        exitButton.setContentAreaFilled(false);
        exitButton.setForeground(new Color(120, 120, 120));
        exitButton.addActionListener(e -> System.exit(0));
        gbc.gridy = 5;
        gbc.insets = new Insets(30, 8, 10, 8);
        add(exitButton, gbc);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(button.getFont().deriveFont(Font.BOLD, 15f));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(320, 46));
    }
}
