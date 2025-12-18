/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;

public class MenuState implements GameState {
    private static final Logger logger = Logger.getLogger(MenuState.class.getName());
    
    public MenuState() {
        logger.info("MenuState créé");
    }
    
    @Override
    public void handleStart() {
        logger.info("Démarrage du jeu depuis MenuState");
    }
    
    @Override
    public void handlePause() {
        logger.info("Impossible de mettre en pause depuis le menu");
    }
    
    @Override
    public void handleResume() {
        logger.info("Impossible de reprendre depuis le menu");
    }
    
    @Override
    public void handleGameOver() {
        logger.info("Game Over depuis MenuState");
    }
    
    @Override
    public void handleWin() {
        logger.info("Victoire depuis MenuState");
    }
    
    @Override
    public void update() {
        // Pas de mise à jour dans le menu
    }
    
    @Override
    public void render() {
        logger.info("Rendu du menu");
    }
}