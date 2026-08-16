package com.frogcrossing.game.factory;

import com.frogcrossing.game.Car;
import com.frogcrossing.game.Frog;

public interface GameObjectFactory {

    Car createCar(int x, int y, int speed);

    Frog createFrog(int x, int y);
}