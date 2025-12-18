/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;

public class WinState implements GameState {
    private static final Logger logger = Logger.getLogger(WinState.class.getName());
    
    public WinState() {
        logger.info("WinState créé");
    }
    
    @Override
    public void handleStart() {
        logger.info("Nouvelle partie depuis WinState");
    }
    
    @Override
    public void handlePause() {
        logger.info("Impossible de mettre en pause depuis WinState");
    }
    
    @Override
    public void handleResume() {
        logger.info("Impossible de reprendre depuis WinState");
    }
    
    @Override
    public void handleGameOver() {
        logger.info("Impossible d'avoir Game Over depuis WinState");
    }
    
    @Override
    public void handleWin() {
        logger.info("Déjà dans l'état WinState");
    }
    
    @Override
    public void update() {
        // Pas de mise à jour dans WinState
    }
    
    @Override
    public void render() {
        logger.info("Affichage de l'écran de victoire");
    }
}