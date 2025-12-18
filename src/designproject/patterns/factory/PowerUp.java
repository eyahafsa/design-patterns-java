/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.patterns.factory;

import designproject.core.Snake;

public interface PowerUp {
    void apply(Snake snake);  // CORRECTION : méthode apply() prend un Snake
    String getName();
}