package com.frogcrossing;

import com.frogcrossing.gui.GamePanel;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("🐸 Frog Crossing Game");

        GamePanel gamePanel = new GamePanel();

        // =========================
        // RESTART BUTTON
        // =========================

        JButton restartButton = new JButton("Restart Game");

        restartButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        restartButton.setFocusPainted(false);

        restartButton.setPreferredSize(
                new Dimension(140, 35)
        );

        restartButton.addActionListener(e -> {
            gamePanel.restartGame();
            gamePanel.requestFocusInWindow();
        });

        // =========================
        // BOTTOM PANEL
        // =========================

        JPanel bottomPanel = new JPanel();

        bottomPanel.setPreferredSize(
                new Dimension(800, 50)
        );

        bottomPanel.add(restartButton);

        // =========================
        // FRAME
        // =========================

        frame.setLayout(new BorderLayout());

        frame.add(gamePanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(800, 650);

        frame.setResizable(false);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

        // Keyboard focus
        gamePanel.requestFocusInWindow();

        // =========================
        // GAME TIMER
        // =========================

        Timer timer = new Timer(30, e -> {
            gamePanel.updateGame();
        });

        timer.start();
    }
}