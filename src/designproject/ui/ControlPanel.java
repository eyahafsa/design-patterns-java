package designproject.ui;

import javax.swing.*;
import java.awt.*;
import designproject.states.GameStateContext;
import designproject.core.SnakeGame;
import designproject.states.MenuState;
import designproject.states.PlayingState;
import designproject.states.PausedState;
import designproject.states.GameOverState;

public class ControlPanel extends JPanel {
    private JButton startButton;
    private JButton pauseButton;
    private JButton resumeButton;
    private JButton restartButton;
    private GameStateContext stateContext;
    private SnakeGameUI gameUI;
    private SnakeGame game;
    
    public ControlPanel(GameStateContext stateContext, SnakeGameUI gameUI) {
        this.stateContext = stateContext;
        this.gameUI = gameUI;
        this.game = gameUI.getGame();
        
        setLayout(new FlowLayout());
        
        startButton = new JButton("Démarrer");
        pauseButton = new JButton("Pause");
        resumeButton = new JButton("Reprendre");
        restartButton = new JButton("Redémarrer");
        
        startButton.addActionListener(e -> {
            System.out.println("[JEU] Démarré!");
            game.setGameRunning(true);
            stateContext.setState(new PlayingState());
            updateButtons();
            gameUI.requestFocusInWindow();
        });
        
        pauseButton.addActionListener(e -> {
            game.setGameRunning(false);
            stateContext.setState(new PausedState());
            updateButtons();
            gameUI.requestFocusInWindow();
        });
        
        resumeButton.addActionListener(e -> {
            game.setGameRunning(true);
            stateContext.setState(new PlayingState());
            updateButtons();
            gameUI.requestFocusInWindow();
        });
        
        restartButton.addActionListener(e -> {
            gameUI.dispose();
            new SnakeGameUI().setVisible(true);
        });
        
        add(startButton);
        add(pauseButton);
        add(resumeButton);
        add(restartButton);
        
        updateButtons();
    }
    
    public void updateButtons() {
        startButton.setEnabled(stateContext.getState() instanceof MenuState);
        pauseButton.setEnabled(stateContext.getState() instanceof PlayingState);
        resumeButton.setEnabled(stateContext.getState() instanceof PausedState);
        restartButton.setEnabled(true);
    }
}