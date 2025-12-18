/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;

public class PlayingState implements GameState {
    private static final Logger logger = Logger.getLogger(PlayingState.class.getName());
    
    public PlayingState() {
        logger.info("PlayingState créé - Jeu en cours");
    }
    
    @Override
    public void handleStart() {
        logger.info("Le jeu est déjà démarré");
    }
    
    @Override
    public void handlePause() {
        logger.info("Mise en pause du jeu");
    }
    
    @Override
    public void handleResume() {
        logger.info("Le jeu est déjà en cours");
    }
    
    @Override
    public void handleGameOver() {
        logger.info("Game Over!");
    }
    
    @Override
    public void handleWin() {
        logger.info("Le joueur a gagné!");
    }
    
    @Override
    public void update() {
        logger.fine("Mise à jour de la logique du jeu");
    }
    
    @Override
    public void render() {
        logger.fine("Rendu du jeu en cours");
    }
}