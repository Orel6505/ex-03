package com.sapir.assig3_2;

public class Gamer extends Thread {
    private int goodFlipsCounter = 0;
    private GamePlay game;

    public Gamer(String name, GamePlay game) {
        super(name);
        this.game = game;
    }

    @Override
    public void run() {
        play();
    }

    private void play() {
        while (!isInterrupted() && game.getNumOfRounds() <= 10) {
            goodFlipsCounter += game.flipCoin();

            try {
                Thread.sleep(1000); // Sleep 1 second between flips
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }

    public int getScore() {
        return goodFlipsCounter;
    }
}