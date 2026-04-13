package com.blackout;

public class GameManager {
    
    // VIVA POINT: Singleton Pattern - Step 1: A private static instance of itself.
    private static GameManager instance;
    
    // The GameManager holds our encapsulated Player object
    private Player player;

    // VIVA POINT: Singleton Pattern - Step 2: A private constructor. 
    // No other class can use 'new GameManager()'.
    private GameManager() {
        this.player = new Player();
    }

    // VIVA POINT: Singleton Pattern - Step 3: The public getter.
    // This is the ONLY way to access the GameManager.
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager(); // Create it only if it doesn't exist
        }
        return instance;
    }

    // Get the current player state
    public Player getPlayer() {
        return player;
    }

    // A method to reset the game if they die
    public void resetGame() {
        this.player = new Player();
    }
}