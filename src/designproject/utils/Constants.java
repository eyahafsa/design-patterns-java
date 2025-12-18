/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.utils;

import java.awt.Color;

public class Constants {
    // Dimensions
    public static final int BOARD_WIDTH = 400;
    public static final int BOARD_HEIGHT = 400;
    public static final int UNIT_SIZE = 10;
    public static final int GAME_UNITS = (BOARD_WIDTH * BOARD_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    
    // Vitesses
    public static final int NORMAL_DELAY = 100;
    public static final int FAST_DELAY = 50;
    public static final int SLOW_DELAY = 150;
    
    // Scores
    public static final int FOOD_SCORE = 10;
    public static final int WIN_SCORE = 100;
    
    // Directions
    public static final int UP = 0;
    public static final int DOWN = 1;
    public static final int LEFT = 2;
    public static final int RIGHT = 3;
    
    // Couleurs
    public static final Color SNAKE_COLOR = Color.GREEN;
    public static final Color FOOD_COLOR = Color.RED;
    public static final Color BACKGROUND_COLOR = Color.BLACK;
}