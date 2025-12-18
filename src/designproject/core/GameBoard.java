/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.core;

/**
 *
 * @author Extreme PC
 */

import java.awt.Graphics;
import designproject.utils.Constants;

public class GameBoard {
    private int width;
    private int height;
    
    public GameBoard() {
        this.width = Constants.BOARD_WIDTH;
        this.height = Constants.BOARD_HEIGHT;
    }
    
    public void draw(Graphics g) {
        // Dessiner la grille
        g.setColor(Constants.BACKGROUND_COLOR);
        g.fillRect(0, 0, width, height);
        
        // Dessiner les lignes de la grille (optionnel)
        g.setColor(new java.awt.Color(50, 50, 50));
        for (int i = 0; i <= width; i += Constants.UNIT_SIZE) {
            g.drawLine(i, 0, i, height);
        }
        for (int i = 0; i <= height; i += Constants.UNIT_SIZE) {
            g.drawLine(0, i, width, i);
        }
    }
    
    public boolean isOutOfBounds(int x, int y) {
        return x < 0 || x >= width / Constants.UNIT_SIZE || 
               y < 0 || y >= height / Constants.UNIT_SIZE;
    }
    
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}