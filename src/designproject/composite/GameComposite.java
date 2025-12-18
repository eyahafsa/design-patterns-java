/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.composite;


import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class GameComposite implements GameComponent {
    private List<GameComponent> components = new ArrayList<>();
    private String name;
    
    public GameComposite(String name) {
        this.name = name;
    }
    
    @Override
    public void update() {
        for (GameComponent component : components) {
            component.update();
        }
    }
    
    @Override
    public void render(Graphics g) {
        for (GameComponent component : components) {
            component.render(g);
        }
    }
    
    @Override
    public void add(GameComponent component) {
        components.add(component);
    }
    
    @Override
    public void remove(GameComponent component) {
        components.remove(component);
    }
    
    @Override
    public GameComponent getChild(int index) {
        if (index >= 0 && index < components.size()) {
            return components.get(index);
        }
        return null;
    }
    
    public int getChildCount() {
        return components.size();
    }
    
    public String getName() {
        return name;
    }
}