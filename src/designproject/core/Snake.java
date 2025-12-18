/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package designproject.core;

import java.awt.Graphics;
import java.awt.Point;
import java.util.LinkedList;

public class Snake {
    private LinkedList<Point> body;
    private int direction; // 0 = haut, 1 = bas, 2 = gauche, 3 = droite

    public Snake() {
        body = new LinkedList<>();
        body.add(new Point(10, 10)); // Position initiale du serpent
        direction = 3; // Direction initiale (droite)
    }

    public LinkedList<Point> getBody() {
        return body;
    }
    
    // AJOUT: Méthode pour obtenir la direction actuelle
    public int getDirection() {
        return direction;
    }

    public void setDirection(int direction) {
        // Empêcher le demi-tour
        if ((this.direction == 0 && direction == 1) ||
            (this.direction == 1 && direction == 0) ||
            (this.direction == 2 && direction == 3) ||
            (this.direction == 3 && direction == 2)) {
            return;
        }
        this.direction = direction;
    }

    public void move() {
        Point head = body.getFirst();
        Point newHead = null;

        switch (direction) {
            case 0: newHead = new Point(head.x, head.y - 1); break;
            case 1: newHead = new Point(head.x, head.y + 1); break;
            case 2: newHead = new Point(head.x - 1, head.y); break;
            case 3: newHead = new Point(head.x + 1, head.y); break;
        }

        body.addFirst(newHead);
        body.removeLast();
    }

    public void grow() {
        Point tail = body.getLast();
        body.addLast(new Point(tail.x, tail.y));
    }

    public void draw(Graphics g) {
        for (Point p : body) {
            g.fillRect(p.x * 10, p.y * 10, 10, 10);
        }
    }
}