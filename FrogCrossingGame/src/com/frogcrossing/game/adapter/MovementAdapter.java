package com.frogcrossing.game.adapter;

import com.frogcrossing.game.Frog;

public class MovementAdapter implements FrogMovement {

    private OldMovement oldMovement;

    public MovementAdapter() {
        oldMovement = new OldMovement();
    }

    @Override
    public void move(Frog frog, String direction) {
        oldMovement.moveFrog(frog, direction);
    }
}