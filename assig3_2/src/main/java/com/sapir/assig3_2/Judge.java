package com.sapir.assig3_2;

public class Judge extends Thread {
    private GamePlay game;

    public Judge(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                game.makeCoinAvail(false);
                Thread.sleep(1000);

                game.makeCoinAvail(true);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}