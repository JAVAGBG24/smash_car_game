package org.example.core;

import org.example.entities.Player;
import org.example.entities.PlayerVehicle;
import org.example.cash.CashManager;
import org.example.core.NewGame;
import org.example.core.EndGame;

/**
 * BAD EXAMPLE - God Object Anti-Pattern!
 * This GameManager does too much and knows about too many things.
 * It violates Single Responsibility Principle.
 */

//TODO: Refactor this class into multiple classes!
public class GameManager {
    // Singleton Pattern - this part is actually good...
    private static GameManager instance = new GameManager();
    private CashManager cashManager = new CashManager();
    private NewGame newGame = new NewGame();
    private EndGame endGame = new EndGame();

    private GameManager() {
        // private constructor for singleton
    }

    public static GameManager getInstance() {
        return instance;
    }

    public void newGame() {
        Player player = newGame.player;


        System.out.println("🎮 NEW GAME STARTED 🎮");

        // managing game loop
        int turnCount = 0;
        final int MAX_TURNS = 20;

        while (player.isAlive() && turnCount < MAX_TURNS) {
            turnCount++;
            System.out.println("\n=== TURN " + turnCount + "/" + MAX_TURNS + " ===");

            // 4. executing scene logic
            scene.execute();

            // making player drive
            player.drive();

            // managing game state display
            System.out.printf("📊 Health=%d, Cash=%d, PowerUp=%s%n",
                    player.getPlayerHealth().getHealthUnits(),
                    cashManager.getCash(),
                    player.getPowerUp().toString());

            try { Thread.sleep(800); } catch (InterruptedException e) {}
        }

        // handling game end
        endGame.gameOver();
    }
}