/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.utils;

import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.io.IOException;

public class GameLogger {
    private static Logger logger = Logger.getLogger("GameLogger");
    private static boolean initialized = false;
    
    public static void initialize() {
        if (!initialized) {
            try {
                FileHandler fh = new FileHandler("game.log", true);
                fh.setFormatter(new SimpleFormatter());
                logger.addHandler(fh);
                logger.setUseParentHandlers(false);
                initialized = true;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void logInfo(String message) {
        initialize();
        logger.info(message);
    }
    
    public static void logWarning(String message) {
        initialize();
        logger.warning(message);
    }
    
    public static void logSevere(String message) {
        initialize();
        logger.severe(message);
    }
}