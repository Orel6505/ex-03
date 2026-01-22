package com.sapir.assig3_2;

import java.util.Random;

public class GamePlay {
    private boolean coin_available_ = false;
    private int rounds_counter_ = 0;
    private Random random = new Random();

    public synchronized void makeCoinAvail(boolean val) {
        this.coin_available_ = val;
        if (this.coin_available_) {
            notifyAll();
        }
    }

    public synchronized int flipCoin() {
        while (!coin_available_) {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting for coin");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return 0;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        System.out.println(Thread.currentThread().getName() + " is flipping coin");
        coin_available_ = false;
        rounds_counter_++;
        int result = random.nextInt(2);
        coin_available_ = true;
        notifyAll();
        return result;
    }

    public synchronized int getNumOfRounds() {
        return rounds_counter_;
    }
}