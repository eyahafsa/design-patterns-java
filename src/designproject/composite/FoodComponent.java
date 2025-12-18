/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.composite;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;
import designproject.utils.Constants;

public class FoodComponent implements GameComponent {
    private Point position;
    private Color color;
    
    public FoodComponent(Point position) {
        this.position = position;
        this.color = Constants.FOOD_COLOR;
    }
    
    @Override
    public void update() {
        // La nourriture ne se met pas à jour
    }
    
    @Override
    public void render(Graphics g) {
        g.setColor(color);
        g.fillRect(position.x * Constants.UNIT_SIZE, 
                  position.y * Constants.UNIT_SIZE, 
                  Constants.UNIT_SIZE, 
                  Constants.UNIT_SIZE);
    }
    
    @Override
    public void add(GameComponent component) {
        // Leaf node
    }
    
    @Override
    public void remove(GameComponent component) {
        // Leaf node
    }
    
    @Override
    public GameComponent getChild(int index) {
        return null;
    }
    
    public Point getPosition() {
        return position;
    }
}