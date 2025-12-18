/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

import java.util.logging.Logger;

public class GameOverState implements GameState {
    private static final Logger logger = Logger.getLogger(GameOverState.class.getName());
    
    public GameOverState() {
        logger.info("GameOverState créé");
    }
    
    @Override
    public void handleStart() {
        logger.info("Redémarrage du jeu depuis GameOver");
    }
    
    @Override
    public void handlePause() {
        logger.info("Impossible de mettre en pause depuis GameOver");
    }
    
    @Override
    public void handleResume() {
        logger.info("Impossible de reprendre depuis GameOver");
    }
    
    @Override
    public void handleGameOver() {
        logger.info("Déjà dans l'état GameOver");
    }
    
    @Override
    public void handleWin() {
        logger.info("Impossible de gagner depuis GameOver");
    }
    
    @Override
    public void update() {
        // Pas de mise à jour dans GameOver
    }
    
    @Override
    public void render() {
        logger.info("Affichage de l'écran Game Over");
    }
}