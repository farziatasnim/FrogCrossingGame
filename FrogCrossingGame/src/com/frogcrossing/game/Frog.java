package com.frogcrossing.game;

import javax.swing.ImageIcon;
import java.awt.*;

public class Frog {

    private int x;
    private int y;
    private Image image;

    public Frog(int x, int y) {

        this.x = x;
        this.y = y;

        image = new ImageIcon(
                "src/com/frogcrossing/resources/frog.png"
        ).getImage();
    }

    public void moveUp() {
        y -= 20;
    }

    public void moveDown() {
        y += 20;
    }

    public void moveLeft() {
        x -= 20;
    }

    public void moveRight() {
        x += 20;
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, 50, 50, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 50, 50);
    }
}