/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.composite;

import java.awt.Graphics;
import designproject.core.Snake;

public class SnakeComponent implements GameComponent {
    private Snake snake;
    
    public SnakeComponent(Snake snake) {
        this.snake = snake;
    }
    
    @Override
    public void update() {
        snake.move();
    }
    
    @Override
    public void render(Graphics g) {
        snake.draw(g);
    }
    
    @Override
    public void add(GameComponent component) {
        // Leaf node, ne peut pas ajouter d'enfants
    }
    
    @Override
    public void remove(GameComponent component) {
        // Leaf node, ne peut pas retirer d'enfants
    }
    
    @Override
    public GameComponent getChild(int index) {
        return null; // Leaf node n'a pas d'enfants
    }
}