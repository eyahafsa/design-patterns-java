/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;

public class PausedState implements GameState {
    private static final Logger logger = Logger.getLogger(PausedState.class.getName());
    
    public PausedState() {
        logger.info("PausedState créé");
    }
    
    @Override
    public void handleStart() {
        logger.info("Impossible de démarrer depuis l'état Pause");
    }
    
    @Override
    public void handlePause() {
        logger.info("Le jeu est déjà en pause");
    }
    
    @Override
    public void handleResume() {
        logger.info("Reprise du jeu");
    }
    
    @Override
    public void handleGameOver() {
        logger.info("Game Over depuis l'état Pause");
    }
    
    @Override
    public void handleWin() {
        logger.info("Victoire depuis l'état Pause");
    }
    
    @Override
    public void update() {
        logger.fine("Jeu en pause - pas de mise à jour");
    }
    
    @Override
    public void render() {
        logger.fine("Rendu de l'écran de pause");
    }
}