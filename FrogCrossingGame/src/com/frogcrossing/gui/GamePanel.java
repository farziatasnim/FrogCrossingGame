package com.frogcrossing.gui;

import com.frogcrossing.game.Car;
import com.frogcrossing.game.Frog;
import com.frogcrossing.game.adapter.FrogMovement;
import com.frogcrossing.game.adapter.MovementAdapter;
import com.frogcrossing.game.factory.BasicGameFactory;
import com.frogcrossing.game.factory.GameObjectFactory;
import com.frogcrossing.game.manager.GameManager;
import com.frogcrossing.game.state.GameOverState;
import com.frogcrossing.game.state.GameState;
import com.frogcrossing.game.state.PlayingState;
import com.frogcrossing.game.state.WinState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements KeyListener {

    private Frog frog;

    private Car car1;
    private Car car2;
    private Car car3;

    private GameState state;
    private GameManager manager;

    private GameObjectFactory factory;
    private FrogMovement movement;

    public GamePanel() {

        manager = GameManager.getInstance();

        factory = new BasicGameFactory();

        movement = new MovementAdapter();

        frog = factory.createFrog(380, 520);

        // Prototype
        Car prototype = factory.createCar(100, 190, 3);

        car1 = prototype.cloneCar();
        car1.setPosition(100, 190);
        car1.setSpeed(3);

        car2 = prototype.cloneCar();
        car2.setPosition(550, 300);
        car2.setSpeed(-4);

        car3 = prototype.cloneCar();
        car3.setPosition(250, 410);
        car3.setSpeed(2);

        state = new PlayingState();

        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        // =========================
        // BACKGROUND
        // =========================

        // Top Safe Zone
        g.setColor(new Color(72, 150, 72));
        g.fillRect(0, 0, width, 120);

        // Bottom Starting Zone
        g.setColor(new Color(72, 150, 72));
        g.fillRect(0, 480, width, height - 480);

        // =========================
        // GRASS DETAILS
        // =========================

        drawGrass(g, width, 0, 120);
        drawGrass(g, width, 480, height - 480);

        // =========================
        // FINISH LINE
        // =========================

        g.setColor(Color.WHITE);
        g.fillRect(0, 100, width, 20);

        g.setColor(Color.BLACK);

        for (int x = 0; x < width; x += 40) {
            if ((x / 40) % 2 == 0) {
                g.fillRect(x, 100, 20, 20);
            }
        }

        // Finish text
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("SAFE ZONE", 20, 85);

        // =========================
        // ROAD
        // =========================

        g.setColor(new Color(55, 55, 55));
        g.fillRect(0, 120, width, 360);

        // Road edges
        g.setColor(new Color(230, 230, 230));
        g.fillRect(0, 120, width, 5);
        g.fillRect(0, 475, width, 5);

        // =========================
        // ROAD LANE MARKINGS
        // =========================

        g.setColor(new Color(245, 245, 245));

        // Lane 1
        for (int x = 0; x < width; x += 60) {
            g.fillRect(x, 235, 35, 5);
        }

        // Lane 2
        for (int x = 0; x < width; x += 60) {
            g.fillRect(x, 355, 35, 5);
        }

        // =========================
        // ROAD SIDE MARKINGS
        // =========================

        g.setColor(new Color(255, 190, 0));

        for (int x = 0; x < width; x += 50) {
            g.fillRect(x, 125, 25, 4);
            g.fillRect(x, 471, 25, 4);
        }

        // =========================
        // TITLE
        // =========================

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("FROG CROSSING", 20, 35);

        // =========================
        // SCORE
        // =========================

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + manager.getScore(), width - 120, 35);

        // =========================
        // INSTRUCTION
        // =========================

        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString("Use Arrow Keys", width / 2 - 50, height - 15);

        // =========================
        // CAR SHADOWS
        // =========================

        g.setColor(new Color(25, 25, 25, 100));

        g.fillOval(95, 230, 80, 15);
        g.fillOval(545, 340, 80, 15);
        g.fillOval(245, 450, 80, 15);

        // =========================
        // CARS
        // =========================

        car1.draw(g);
        car2.draw(g);
        car3.draw(g);

        // =========================
        // FROG
        // =========================

        frog.draw(g);

        // =========================
        // GAME OVER
        // =========================

        if (state instanceof GameOverState) {

            drawOverlay(g, width, height);

            g.setColor(new Color(220, 40, 40));
            g.setFont(new Font("Arial", Font.BOLD, 45));

            String text = "GAME OVER";

            int textWidth = g.getFontMetrics().stringWidth(text);

            g.drawString(
                    text,
                    (width - textWidth) / 2,
                    height / 2
            );

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 18));

            String message = "Press Restart Game";

            int messageWidth = g.getFontMetrics().stringWidth(message);

            g.drawString(
                    message,
                    (width - messageWidth) / 2,
                    height / 2 + 40
            );
        }

        // =========================
        // WIN
        // =========================

        if (state instanceof WinState) {

            drawOverlay(g, width, height);

            g.setColor(new Color(255, 210, 0));
            g.setFont(new Font("Arial", Font.BOLD, 50));

            String text = "YOU WIN!";

            int textWidth = g.getFontMetrics().stringWidth(text);

            g.drawString(
                    text,
                    (width - textWidth) / 2,
                    height / 2
            );

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 18));

            String message = "Frog reached the safe zone!";

            int messageWidth = g.getFontMetrics().stringWidth(message);

            g.drawString(
                    message,
                    (width - messageWidth) / 2,
                    height / 2 + 40
            );
        }
    }

    // =========================
    // GRASS DETAILS
    // =========================

    private void drawGrass(Graphics g, int width, int startY, int grassHeight) {

        g.setColor(new Color(45, 120, 45));

        for (int x = 20; x < width; x += 55) {

            int y = startY + 25;

            if (y < startY + grassHeight) {
                g.fillRect(x, y, 3, 12);
                g.fillRect(x + 5, y - 5, 3, 17);
            }
        }

        // Small flowers
        g.setColor(Color.WHITE);

        for (int x = 40; x < width; x += 100) {

            int y = startY + 65;

            if (y < startY + grassHeight) {
                g.fillOval(x, y, 6, 6);
                g.fillOval(x + 5, y, 6, 6);
                g.fillOval(x + 2, y - 4, 6, 6);
            }
        }
    }

    // =========================
    // GAME OVER / WIN OVERLAY
    // =========================

    private void drawOverlay(Graphics g, int width, int height) {

        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, width, height);
    }

    // =========================
    // GAME UPDATE
    // =========================

    public void updateGame() {

        if (!(state instanceof PlayingState)) {
            return;
        }

        car1.move();
        car2.move();
        car3.move();

        checkCollision();
        checkWin();

        repaint();
    }

    // =========================
    // COLLISION
    // =========================

    private void checkCollision() {

        if (frog.getBounds().intersects(car1.getBounds()) ||
                frog.getBounds().intersects(car2.getBounds()) ||
                frog.getBounds().intersects(car3.getBounds())) {

            state = new GameOverState();
        }
    }

    // =========================
    // WIN
    // =========================

    private void checkWin() {

        if (frog.getBounds().y <= 120) {

            manager.addScore();

            state = new WinState();
        }
    }

    // =========================
    // RESTART
    // =========================

    public void restartGame() {

        frog = factory.createFrog(380, 520);

        Car prototype = factory.createCar(100, 190, 3);

        car1 = prototype.cloneCar();
        car1.setPosition(100, 190);
        car1.setSpeed(3);

        car2 = prototype.cloneCar();
        car2.setPosition(550, 300);
        car2.setSpeed(-4);

        car3 = prototype.cloneCar();
        car3.setPosition(250, 410);
        car3.setSpeed(2);

        state = new PlayingState();

        manager.resetScore();

        requestFocusInWindow();

        repaint();
    }

    // =========================
    // KEYBOARD
    // =========================

    @Override
    public void keyPressed(KeyEvent e) {

        if (!(state instanceof PlayingState)) {
            return;
        }

        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
                movement.move(frog, "UP");
                break;

            case KeyEvent.VK_DOWN:
                movement.move(frog, "DOWN");
                break;

            case KeyEvent.VK_LEFT:
                movement.move(frog, "LEFT");
                break;

            case KeyEvent.VK_RIGHT:
                movement.move(frog, "RIGHT");
                break;
        }

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}