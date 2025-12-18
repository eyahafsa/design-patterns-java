package designproject.core;

import designproject.patterns.singleton.GameManager;
import designproject.states.GameStateContext;
import java.awt.Point;
import javax.swing.JOptionPane;

public class SnakeGame {
    private Snake snake;
    private Point food;
    private int score;
    private GameStateContext stateContext;
    private GameManager gameManager;
    private boolean gameRunning = false;
    private boolean gamePaused;
    
    public SnakeGame() {
        snake = new Snake();
        stateContext = new GameStateContext(); // Démarre avec MenuState
        gameManager = GameManager.getInstance();
        score = 0;
        spawnFood();
        gameRunning = false;
    }
    public Snake getSnake() {
        return snake;
    }
   public GameStateContext getStateContext() {
        return stateContext;
    }
    
    // AJOUTEZ CETTE MÉTHODE
    public boolean isGameRunning() {
        return gameRunning;
    }
    
    // AJOUTEZ CETTE MÉTHODE
    public void setGameRunning(boolean running) {
        this.gameRunning = running;
    } 
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    public void applyPowerUp(String type) {
        System.out.println("Power-up: " + type);
        switch (type.toLowerCase()) {
            case "speed":
                snake = new designproject.decorators.FastSnake(snake);
                break;
            case "shield":
                snake = new designproject.decorators.ShieldSnakeDecorator(snake);
                break;
            case "invincible":
                snake = new designproject.decorators.InvincibleSnakeDecorator(snake);
                break;
        }
    }
    
    public Point getFood() {
        return food;
    }
    
    public int getScore() {
        return score;
    }
    
 
    public boolean isGamePaused() {
        return gamePaused;
    }
    
    public void startGame() {
        gameRunning = true;
        gamePaused = false;
    }
    
    public void pauseGame() {
        gamePaused = true;
    }
    
    public void resumeGame() {
        gamePaused = false;
    }
    
    public void resetGame() {
        snake = new Snake();
        score = 0;
        gameRunning = false;
        gamePaused = false;
        spawnFood();
    }
    
    public void spawnFood() {
        int maxX = designproject.utils.Constants.BOARD_WIDTH / designproject.utils.Constants.UNIT_SIZE;
        int maxY = designproject.utils.Constants.BOARD_HEIGHT / designproject.utils.Constants.UNIT_SIZE;
        
        food = new Point((int)(Math.random() * maxX), (int)(Math.random() * maxY));
        while (snake.getBody().contains(food)) {
            food = new Point((int)(Math.random() * maxX), (int)(Math.random() * maxY));
        }
    }
    
    public void updateGame() {
        if (gameRunning && !gamePaused) {
            snake.move();
            
            Point head = snake.getBody().getFirst();
            int maxX = designproject.utils.Constants.BOARD_WIDTH / designproject.utils.Constants.UNIT_SIZE;
            int maxY = designproject.utils.Constants.BOARD_HEIGHT / designproject.utils.Constants.UNIT_SIZE;
            
            if (head.x < 0 || head.x >= maxX || head.y < 0 || head.y >= maxY) {
                System.out.println("[GAME OVER] Collision avec le mur! Position: (" + head.x + "," + head.y + ")");
                gameRunning = false;
                JOptionPane.showMessageDialog(null, 
                    "Game Over!\nScore: " + score + "\nLe serpent a touché un mur!",
                    "Game Over", 
                    JOptionPane.INFORMATION_MESSAGE);
                resetGame();
                return;
            }
            
            if (head.equals(food)) {
                System.out.println("[SCORE] +10 points! Total: " + (score + 10));
                snake.grow();
                score += 10;
                spawnFood();
                
                if (score >= 100) {
                    gameRunning = false;
                    JOptionPane.showMessageDialog(null, 
                        "🎉 VICTOIRE!\nScore final: " + score,
                        "Victoire!", 
                        JOptionPane.INFORMATION_MESSAGE);
                    resetGame();
                }
            }
        }
    }
}