/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class ScoreSubject {
    private List<ScoreObserver> observers = new ArrayList<>();
    private int score;
    
    public void addObserver(ScoreObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(ScoreObserver observer) {
        observers.remove(observer);
    }
    
    public void setScore(int score) {
        this.score = score;
        notifyObservers();
    }
    
    private void notifyObservers() {
        for (ScoreObserver observer : observers) {
            observer.updateScore(score);
        }
    }
    
    public int getScore() {
        return score;
    }
}