package com.frogcrossing.game;

import javax.swing.ImageIcon;
import java.awt.*;

public class Car implements Cloneable {

    private int x;
    private int y;
    private int speed;
    private Image image;

    public Car(int x, int y, int speed) {

        this.x = x;
        this.y = y;
        this.speed = speed;

        image = new ImageIcon(
                "src/com/frogcrossing/resources/car.png"
        ).getImage();
    }

    public Car cloneCar() {

        try {
            return (Car) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void move() {

        x += speed;

        if (x > 800) {
            x = -80;
        }

        if (x < -80) {
            x = 800;
        }
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, 70, 50, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 70, 50);
    }
}