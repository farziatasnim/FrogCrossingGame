package com.frogcrossing.game.manager;

public class GameManager {

    private static GameManager instance;
    private int score = 0;

    private GameManager() {
    }

    public static GameManager getInstance() {

        if (instance == null) {
            instance = new GameManager();
        }

        return instance;
    }

    public void addScore() {
        score++;
    }

    public void resetScore() {
        score = 0;
    }

    public int getScore() {
        return score;
    }
}