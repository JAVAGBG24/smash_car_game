package org.example.entities;

import org.example.core.GameManager;
import org.example.objects.powerUps.NoPowerUp;
import org.example.objects.powerUps.PowerUp;
import org.example.objects.vehicles.Vehicle;

/**
 * Purpose: Should represent the player character.
 * It should be a composite object that contains the player's health,
 * vehicle, and active power-up.
 * Key Actions: drive() (simulates movement),
 * applyDamage() (delegates damage calculation to the active power-up), and steering methods.
 * Strategy Pattern (partially): The ApplyDamage method delegates
 * its behavior to the current PowerUp object. The PowerUp acts as a strategy for handling damage.
 */

// TODO: Implement the player class using DESIGN PRINCIPLE: Composition over Inheritance
// TODO: Implement DESIGN PATTERN: Strategy Pattern (partially) The applyDamage method should delegate its
// TODO: behaviour to the current PowerUp object. The PowerUp object should act as a strategy for handling damage.

public class Player extends GameObject {
    
    //parameters
    private PlayerHealth playerHealth;
    private final PlayerVehicle playerVehicle;
    private PowerUp powerUp;
    
    public Player(int health, PlayerVehicle playerVehicle) {
        this.playerVehicle = playerVehicle;
        this.powerUp = new NoPowerUp();
        this.playerHealth = new PlayerHealth(health);
    }
    
    
    
    //methods
    public boolean isAlive() {
        return playerHealth.getPlayerState() != PlayerState.DEAD;
    }
    
    public PlayerHealth getPlayerHealth() {
        return playerHealth;
    }
    
    public PlayerVehicle getPlayerVehicle() {
        return playerVehicle;
    }
    
    public PowerUp getPowerUp() {
        return powerUp;
    }
    
    public void setPowerUp(PowerUp powerUp) {
        this.powerUp = powerUp;
    }
    
    //applyDamage method needed
    
    public void drive() {
        System.out.println("Player is driving " + playerVehicle.getName() + " at " + playerVehicle.getTopSpeed() + "km/h");
        playerVehicle.up();
    }
    
    
    public void applyDamage(int damage, int cash) {
        powerUp.applyPowerup(this, damage, cash);
        GameManager.getInstance().cashManager.addCash(cash);
    }
    
}