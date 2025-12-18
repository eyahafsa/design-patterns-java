package designproject.decorators;

import designproject.core.Snake;
import javax.swing.JOptionPane;

public class FastSnake extends SnakeDecorator {
    
    public FastSnake(Snake snake) {
        super(snake); // Appelle le constructeur parent qui initialise le logger
        logger.info("FastSnake appliqué - Vitesse doublée");
        JOptionPane.showMessageDialog(null, "Speed Boost Activé!", "Power-Up", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void move() {
        // Double mouvement pour vitesse accrue
        snake.move();
        snake.move();
        logger.info("FastSnake: Mouvement double appliqué");
    }
}