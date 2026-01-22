package com.sapir.assig3_2;

public class Main {
    public static void main(String[] args) {
        GamePlay game = new GamePlay();

        Gamer player1 = new Gamer("Orel", game);
        Gamer player2 = new Gamer("Michal", game);
        Judge judge = new Judge(game);

        judge.start();
        player1.start();
        player2.start();

        try {
            player1.join();
            player2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        judge.interrupt();

        int score1 = player1.getScore();
        int score2 = player2.getScore();

        System.out.println("Game Over: Rounds: " + game.getNumOfRounds());
        System.out.println(player1.getName() + " Score: " + score1);
        System.out.println(player2.getName() + " Score: " + score2);

        if (score1 > score2) {
            System.out.println(player1.getName() + " wins");
        } else if (score2 > score1) {
            System.out.println(player2.getName() + " wins");
        } else {
            System.out.println("tie");
        }
    }
}