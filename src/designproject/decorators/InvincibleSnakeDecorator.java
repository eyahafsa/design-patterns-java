package designproject.decorators;

import java.awt.Graphics;
import java.awt.Color;
import designproject.core.Snake;
import javax.swing.JOptionPane;

public class InvincibleSnakeDecorator extends SnakeDecorator {
    private int invincibilityDuration = 50; // frames
    
    public InvincibleSnakeDecorator(Snake snake) {
        super(snake); // Appelle le constructeur parent qui initialise le logger
        logger.info("InvincibleSnakeDecorator appliqué - Invincibilité activée");
        JOptionPane.showMessageDialog(null, "Invincibilité Activée!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void move() {
        snake.move();
        invincibilityDuration--;
        if (invincibilityDuration <= 0) {
            logger.info("Invincibilité expirée");
        }
    }
    
    @Override
    public void draw(Graphics g) {
        snake.draw(g);
        if (invincibilityDuration > 0) {
            // Effet visuel d'invincibilité
            g.setColor(new Color(255, 255, 0, 150));
            for (java.awt.Point p : getBody()) {
                g.fillRect(p.x * 10, p.y * 10, 10, 10);
            }
            logger.fine("Dessin de l'effet d'invincibilité");
        }
    }
    
    public boolean isInvincible() {
        return invincibilityDuration > 0;
    }
}