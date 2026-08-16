package com.frogcrossing;

import com.frogcrossing.gui.GamePanel;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Frog Crossing Game");

        GamePanel gamePanel = new GamePanel();

        JButton restartButton = new JButton("Restart Game");

        restartButton.addActionListener(e -> {
            gamePanel.restartGame();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(restartButton);

        frame.setLayout(new BorderLayout());

        frame.add(gamePanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(800, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        gamePanel.requestFocusInWindow();

        Timer timer = new Timer(30, e -> {
            gamePanel.updateGame();
        });

        timer.start();
    }
}