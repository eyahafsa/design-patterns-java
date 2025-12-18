package designproject.decorators;

import java.awt.Graphics;
import java.awt.Color;
import designproject.core.Snake;
import javax.swing.JOptionPane;

public class ShieldSnakeDecorator extends SnakeDecorator {
    private boolean shieldActive = true;
    private int shieldDuration = 50; // frames
    
    public ShieldSnakeDecorator(Snake snake) {
        super(snake); // Appelle le constructeur parent qui initialise le logger
        logger.info("ShieldSnakeDecorator appliqué - Bouclier activé");
        JOptionPane.showMessageDialog(null, "Bouclier Activé!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void move() {
        snake.move();
        if (shieldActive) {
            shieldDuration--;
            if (shieldDuration <= 0) {
                shieldActive = false;
                logger.info("Bouclier expiré");
            }
        }
    }
    
    @Override
    public void draw(Graphics g) {
        snake.draw(g);
        if (shieldActive) {
            // Effet visuel du bouclier
            g.setColor(new Color(0, 255, 255, 100));
            for (java.awt.Point p : getBody()) {
                g.drawOval(p.x * 10 - 2, p.y * 10 - 2, 14, 14);
            }
            logger.fine("Dessin de l'effet bouclier");
        }
    }
    
    public boolean hasShield() {
        return shieldActive;
    }
}