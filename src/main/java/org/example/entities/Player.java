package org.example.entities;

/**
 * Purpose: Should represent the player character.
 * It should be a composite object that contains the player's health,
 * vehicle, and active power-up.
 * Key Actions: drive() (simulates movement),
 * applyDamage() (delegates damage calculation to the active power-up), and steering methods.
 * Strategy Pattern (partially): The ApplyDamage method delegates
 * its behavior to the current PowerUp object. The PowerUp acts as a strategy for handling damage.
 */

//TODO: Implement the player class using DESIGN PRINCIPLE: Composition over Inheritance
// TODO: Implement DESIGN PATTERN: Strategy Pattern (partially) The applyDamage method should delegate its
// TODO: behaviour to the current PowerUp object. The PowerUp object should act as a strategy for handling damage.

public class Player extends GameObject{

    public Player(int playerHealth, PlayerVehicle playerVehicle) {
        this.playerHealth = playerHealth;
        this.playerVehicle = playerVehicle;
    }

    private int playerHealth;
    private PlayerVehicle playerVehicle;

    private Player player = new Player(life, playerVehicle);

    public int getPlayerHealth() {
        return PlayerHealth;
    }

    public void setPlayerHealth(int playerHealth) {
        this.playerHealth = playerHealth;
    }

    public PlayerVehicle getPlayerVehicle() {
        return playerVehicle;
    }

    public void setPlayerVehicle(PlayerVehicle playerVehicle) {
        this.playerVehicle = playerVehicle;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void applyDamage(int damage, int cash){
        pl
    }

    public void steering(){

    }
}