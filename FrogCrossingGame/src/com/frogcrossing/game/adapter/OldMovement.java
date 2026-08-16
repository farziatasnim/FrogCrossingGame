package com.frogcrossing.game.adapter;

import com.frogcrossing.game.Frog;

public class OldMovement {

    public void moveFrog(Frog frog, String direction) {

        switch (direction) {

            case "UP":
                frog.moveUp();
                break;

            case "DOWN":
                frog.moveDown();
                break;

            case "LEFT":
                frog.moveLeft();
                break;

            case "RIGHT":
                frog.moveRight();
                break;
        }
    }
}