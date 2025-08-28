package org.example.core;

import org.example.entities.Player;

/**
 * Purpose:
 * Should manage the creation, retrieval, and cleanup of Scene objects.
 * It should act as a factory and lifecycle manager for scenes.
 *
 * Key Actions Needed:
 * startNewGame(Player player): Create and initialize the first scene for a new game.
 *
 * getCurrentScene(): Provide access to the active scene.
 *
 * cleanup(): Clear the current scene to free resources.
 *
 * Design Principle:
 * Single Responsibility Principle (SRP): Its only job is to
 * manage scenes, isolating this logic from the GameManager.
 */

//TODO: Implement methods and design principle
public class SceneManager {
    private Scene currentScene;
    
    public void startNewGame(Player player) {
        cleanup();
        currentScene = new Scene();
        currentScene.start(player);
    }
    
    public Scene getCurrentScene() {
        return currentScene;
    }
    
    public void cleanup() {
        if (currentScene != null) {
            currentScene.cleanup();
            currentScene = null;
        }
    }
}
