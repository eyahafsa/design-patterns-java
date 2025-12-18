package designproject.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import designproject.core.SnakeGame;
import designproject.states.GameStateContext;
import designproject.utils.GameLogger;
import designproject.utils.Constants;

public class SnakeGameUI extends JFrame {
    private SnakeGame game;
    private GameStateContext stateContext;
    private GamePanel gamePanel;
    private ControlPanel controlPanel;
    private Timer gameTimer;
    
    public SnakeGameUI() {
        GameLogger.logInfo("Initialisation de l'interface utilisateur");
        
        game = new SnakeGame();
        stateContext = game.getStateContext();
        
        setTitle("Snake Game - Design Patterns");
        setSize(416, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        gamePanel = new GamePanel(game, stateContext);
        controlPanel = new ControlPanel(stateContext, this);
        
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        
        // SOLUTION: Utiliser Key Bindings au lieu de KeyListener (fonctionne sans focus)
        setupKeyBindings();
        
        gameTimer = new Timer(Constants.NORMAL_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (game.isGameRunning()) {
                    game.updateGame();
                }
                gamePanel.repaint();
                controlPanel.updateButtons();
            }
        });
        gameTimer.start();
    }
    
    private void setupKeyBindings() {
        // Utiliser WHEN_IN_FOCUSED_WINDOW pour que ça fonctionne même sans focus direct
        InputMap inputMap = gamePanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = gamePanel.getActionMap();
        
        // Flèche HAUT
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "moveUp");
        actionMap.put("moveUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.getSnake().setDirection(Constants.UP);
            }
        });
        
        // Flèche BAS
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "moveDown");
        actionMap.put("moveDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.getSnake().setDirection(Constants.DOWN);
            }
        });
        
        // Flèche GAUCHE
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moveLeft");
        actionMap.put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.getSnake().setDirection(Constants.LEFT);
            }
        });
        
        // Flèche DROITE
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moveRight");
        actionMap.put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.getSnake().setDirection(Constants.RIGHT);
            }
        });
        
        // ESPACE pour power-up
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "powerUp");
        actionMap.put("powerUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                applyRandomPowerUp();
            }
        });
        
        // ECHAP pour pause
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "togglePause");
        actionMap.put("togglePause", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (stateContext.getState() instanceof designproject.states.PlayingState) {
                    game.setGameRunning(false);
                    stateContext.pause();
                } else if (stateContext.getState() instanceof designproject.states.PausedState) {
                    game.setGameRunning(true);
                    stateContext.resume();
                }
                controlPanel.updateButtons();
            }
        });
    }
    
    private void applyRandomPowerUp() {
        String[] powerUps = {"speed", "shield", "invincible"};
        String randomPowerUp = powerUps[(int)(Math.random() * powerUps.length)];
        
        try {
            game.applyPowerUp(randomPowerUp);
            GameLogger.logInfo("Power-up appliqué: " + randomPowerUp);
        } catch (Exception e) {
            GameLogger.logWarning("Erreur lors de l'application du power-up: " + e.getMessage());
        }
    }
    
    public SnakeGame getGame() {
        return game;
    }
}