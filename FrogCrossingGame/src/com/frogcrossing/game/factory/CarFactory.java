package com.frogcrossing.game.factory;

import com.frogcrossing.game.Car;

public class CarFactory {

    public static Car createCar(int x, int y, int speed) {
        return new Car(x, y, speed);
    }
}