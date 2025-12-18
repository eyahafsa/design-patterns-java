/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.patterns.singleton;

public class GameManager {
    private static GameManager instance;
    private int highScore;
    private int currentLevel;
    private boolean soundEnabled;
    
    private GameManager() {
        highScore = 0;
        currentLevel = 1;
        soundEnabled = true;
    }
    
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }
    
    public int getHighScore() { 
        return highScore; 
    }
    
    public void setHighScore(int score) { 
        if (score > highScore) {
            highScore = score;
        }
    }
    
    public int getCurrentLevel() { 
        return currentLevel; 
    }
    
    public void setCurrentLevel(int level) { 
        currentLevel = level; 
    }
    
    public boolean isSoundEnabled() { 
        return soundEnabled; 
    }
    
    public void setSoundEnabled(boolean enabled) { 
        soundEnabled = enabled; 
    }
}