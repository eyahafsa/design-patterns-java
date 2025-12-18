/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.ui;

import javax.swing.*;
import java.awt.*;
import designproject.core.SnakeGame;
import designproject.states.GameStateContext;
import designproject.utils.Constants;

public class GamePanel extends JPanel {
    private SnakeGame game;
    private GameStateContext stateContext;
    
    public GamePanel(SnakeGame game, GameStateContext stateContext) {
        this.game = game;
        this.stateContext = stateContext;
        setBackground(Constants.BACKGROUND_COLOR);
        setPreferredSize(new Dimension(Constants.BOARD_WIDTH, Constants.BOARD_HEIGHT));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Dessiner le serpent TOUJOURS
        game.getSnake().draw(g);
        
        // Dessiner la nourriture
        g.setColor(Constants.FOOD_COLOR);
        java.awt.Point food = game.getFood();
        g.fillRect(food.x * Constants.UNIT_SIZE, 
                  food.y * Constants.UNIT_SIZE, 
                  Constants.UNIT_SIZE, 
                  Constants.UNIT_SIZE);
        
        // Afficher le score et l'état
        g.setColor(Color.WHITE);
        g.drawString("Score: " + game.getScore(), 10, 20);
        g.drawString("État: " + stateContext.getState().getClass().getSimpleName(), 10, 40);
        
        // Instructions
        g.drawString("Flèches: Déplacer | Espace: Power-up | Échap: Pause", 10, 380);
        
        // Afficher un message selon l'état
        if (stateContext.getState() instanceof designproject.states.PausedState) {
            drawPauseMessage(g);
        } else if (stateContext.getState() instanceof designproject.states.MenuState) {
            drawMenuMessage(g);
        }
    }
    
    private void drawPauseMessage(Graphics g) {
        g.setColor(new Color(255, 255, 255, 200));
        g.fillRect(100, 150, 200, 100);
        g.setColor(Color.BLACK);
        g.drawString("JEU EN PAUSE", 140, 180);
        g.drawString("Appuyez sur 'Reprendre'", 120, 210);
        g.drawString("pour continuer", 140, 230);
    }
    
    private void drawMenuMessage(Graphics g) {
        g.setColor(new Color(255, 255, 255, 200));
        g.fillRect(50, 150, 300, 150);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("SNAKE GAME", 140, 180);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Appuyez sur 'Démarrer' pour jouer", 100, 210);
        g.drawString("Contrôles: Flèches directionnelles", 90, 230);
        g.drawString("Espace: Power-up aléatoire", 110, 250);
        g.drawString("Échap: Pause", 150, 270);
    }
}