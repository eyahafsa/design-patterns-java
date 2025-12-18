/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.patterns.observer;

import javax.swing.JLabel;

public class GameScoreDisplay extends JLabel implements ScoreObserver {
    
    public GameScoreDisplay() {
        super("Score: 0");
    }
    
    @Override
    public void updateScore(int newScore) {
        this.setText("Score: " + newScore);
    }
}