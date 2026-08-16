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

        frog = factory.createFrog(380, 500);

        Car prototype = factory.createCar(100, 200, 3);

        car1 = prototype.cloneCar();
        car1.setPosition(100, 200);

        car2 = prototype.cloneCar();
        car2.setPosition(500, 300);
        car2.setSpeed(-4);

        car3 = prototype.cloneCar();
        car3.setPosition(250, 400);
        car3.setSpeed(2);

        state = new PlayingState();

        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Safe Area
        g.setColor(Color.GREEN);
        g.fillRect(0, 0, getWidth(), 150);

        // Road
        g.setColor(Color.BLUE);
        g.fillRect(0, 150, getWidth(), 300);

        // Starting Area
        g.setColor(Color.GRAY);
        g.fillRect(0, 450, getWidth(), 150);

        // Cars
        car1.draw(g);
        car2.draw(g);
        car3.draw(g);

        // Frog
        frog.draw(g);

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + manager.getScore(), 20, 30);

        // Game Over
        if (state instanceof GameOverState) {

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 270, 280);
        }

        // Win
        if (state instanceof WinState) {

            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("YOU WIN!", 300, 280);
        }
    }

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

    private void checkCollision() {

        if (frog.getBounds().intersects(car1.getBounds()) ||
                frog.getBounds().intersects(car2.getBounds()) ||
                frog.getBounds().intersects(car3.getBounds())) {

            state = new GameOverState();
        }
    }

    private void checkWin() {

        if (frog.getBounds().y <= 150) {

            manager.addScore();
            state = new WinState();
        }
    }

    public void restartGame() {

        frog = factory.createFrog(380, 500);

        Car prototype = factory.createCar(100, 200, 3);

        car1 = prototype.cloneCar();
        car1.setPosition(100, 200);

        car2 = prototype.cloneCar();
        car2.setPosition(500, 300);
        car2.setSpeed(-4);

        car3 = prototype.cloneCar();
        car3.setPosition(250, 400);
        car3.setSpeed(2);

        state = new PlayingState();

        manager.resetScore();

        requestFocusInWindow();
        repaint();
    }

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