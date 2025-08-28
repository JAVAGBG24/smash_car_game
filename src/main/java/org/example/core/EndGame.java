package org.example.core;


import org.example.cash.CashManager;

public class EndGame {

//    public EndGame() {}

    public void gameOver() {
        CashManager cashManager = new CashManager();

        System.out.println("\n💀 GAME OVER 💀");
        System.out.printf("Total cash accumulated: %d%n", cashManager.getCash());
    }
}
