package org.example.entities;

public class PlayerHealth {
    /**
     * Purpose: Should manage the player's health and state.
     * It should encapsulate the health value and automatically
     * update the player's state (HEALTHY, INJURED, etc.) when the health changes.
     */

    // TODO: implement DESIGN PRINCIPLE: Single Responsibility Principle
            //DONE
    
    private PlayerState playerState;
    private int health;
    
    public PlayerHealth(int startingHealth) {
        this.health =  startingHealth;
        setPlayerState();
    }
    
    public PlayerState getPlayerState() {
        return playerState;
    }
    
    public int getHealthUnits() {
        return health;
    }
    
    public void setHealthUnits(int newHealth) {
        health = newHealth;
        setPlayerState();
    }
    
    private void setPlayerState() {
        if (health > 70) {
            playerState = PlayerState.HEALTHY;
        } else if (health >= 25) {
            playerState = PlayerState.INJURED;
        } else if (health >= 1) {
            playerState = PlayerState.CRITICAL;
        } else {
            playerState = PlayerState.DEAD;
        }
    }
}
