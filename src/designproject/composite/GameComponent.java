/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.composite;

import java.awt.Graphics;

public interface GameComponent {
    void update();
    void render(Graphics g);
    void add(GameComponent component);
    void remove(GameComponent component);
    GameComponent getChild(int index);
}