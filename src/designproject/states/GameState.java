/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.states;

public interface GameState {
    void handleStart();
    void handlePause();
    void handleResume();
    void handleGameOver();
    void handleWin();
    void update();
    void render();
}