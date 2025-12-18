package designproject.decorators;

import java.awt.Graphics;
import designproject.core.Snake;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.io.IOException;

public abstract class SnakeDecorator extends Snake {
    protected Snake snake;
    // CORRECTION : rendre le logger protected pour les sous-classes
    protected Logger logger;
    
    public SnakeDecorator(Snake snake) {
        this.snake = snake;
        this.logger = Logger.getLogger(this.getClass().getName());
        setupLogger();
        logger.info("Application du décorateur: " + this.getClass().getSimpleName());
    }
    
    private void setupLogger() {
        try {
            FileHandler fh = new FileHandler("decorator.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void move() {
        snake.move();
    }
    
    @Override
    public void draw(Graphics g) {
        snake.draw(g);
    }
    
    @Override
    public void setDirection(int direction) {
        snake.setDirection(direction);
    }
    
    @Override
    public void grow() {
        snake.grow();
    }
    
    @Override
    public java.util.LinkedList<java.awt.Point> getBody() {
        return snake.getBody();
    }
    
   
}