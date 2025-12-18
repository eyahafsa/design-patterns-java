package designproject;

import designproject.ui.SnakeGameUI;
import javax.swing.SwingUtilities;

public class Designproject {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGameUI gameUI = new SnakeGameUI();
            gameUI.setVisible(true);
        });
    }
}