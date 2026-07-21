package com.guessgame;

import com.guessgame.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to the default cross-platform look and feel
        }

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
