/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.io.IOException;

public class GameStateContext {
    private GameState currentState;
    private static final Logger logger = Logger.getLogger(GameStateContext.class.getName());
    
    public GameStateContext() {
        setupLogger();
        this.currentState = new MenuState();
        logger.info("Initialisation: État Menu");
    }
    
    private void setupLogger() {
        try {
            FileHandler fh = new FileHandler("game_states.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setState(GameState state) {
        this.currentState = state;
        logger.info("Changement d'état vers: " + state.getClass().getSimpleName());
    }
    
    // CORRECTION ICI : ajout de la méthode getCurrentState()
    public GameState getCurrentState() {
        return currentState;
    }
    
    // Si vous aviez une méthode getState() dans votre code original, gardez-la aussi
    public GameState getState() {
        return currentState;
    }
    
    public void start() {
        currentState.handleStart();
    }
    
    public void pause() {
        currentState.handlePause();
    }
    
    public void resume() {
        currentState.handleResume();
    }
    
    public void gameOver() {
        currentState.handleGameOver();
    }
    
    public void win() {
        currentState.handleWin();
    }
    
    public void update() {
        currentState.update();
    }
    
    public void render() {
        currentState.render();
    }
}