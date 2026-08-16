package com.frogcrossing.game.factory;

import com.frogcrossing.game.Car;
import com.frogcrossing.game.Frog;

public class BasicGameFactory implements GameObjectFactory {

    @Override
    public Car createCar(int x, int y, int speed) {
        return new Car(x, y, speed);
    }

    @Override
    public Frog createFrog(int x, int y) {
        return new Frog(x, y);
    }
}