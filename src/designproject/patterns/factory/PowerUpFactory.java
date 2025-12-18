package designproject.patterns.factory;

import designproject.core.Snake;
import designproject.decorators.FastSnake;
import designproject.decorators.ShieldSnakeDecorator;
import designproject.decorators.InvincibleSnakeDecorator;
import javax.swing.JOptionPane;

public class PowerUpFactory {
    
    public static PowerUp createPowerUp(String type) {
        switch (type.toLowerCase()) {
            case "speed":
                return new SpeedPowerUp();
            case "shield":
                return new ShieldPowerUp();
            case "invincible":
                return new InvinciblePowerUp();
            default:
                throw new IllegalArgumentException("Type de power-up inconnu: " + type);
        }
    }
    
    public static class SpeedPowerUp implements PowerUp {
        @Override
        public void apply(Snake snake) {
            // CORRECTION : créer un nouveau FastSnake qui décore le serpent existant
            new FastSnake(snake);
            JOptionPane.showMessageDialog(null, "Speed Boost Activé!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
        }
        
        @Override
        public String getName() {
            return "Speed Boost";
        }
    }
    
    public static class ShieldPowerUp implements PowerUp {
        @Override
        public void apply(Snake snake) {
            // CORRECTION : créer un nouveau ShieldSnakeDecorator
            new ShieldSnakeDecorator(snake);
            JOptionPane.showMessageDialog(null, "Bouclier Activé!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
        }
        
        @Override
        public String getName() {
            return "Shield";
        }
    }
    
    public static class InvinciblePowerUp implements PowerUp {
        @Override
        public void apply(Snake snake) {
            // CORRECTION : créer un nouveau InvincibleSnakeDecorator
            new InvincibleSnakeDecorator(snake);
            JOptionPane.showMessageDialog(null, "Invincibilité Activée!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
        }
        
        @Override
        public String getName() {
            return "Invincibility";
        }
    }
}