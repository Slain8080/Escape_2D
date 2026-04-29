package Escape2D;

import java.util.ArrayList;

import Escape2D.items.Item;

public abstract class Entity {

    App world;

    double hitPoints;
    int moveSpeed;

    int xPos, yPos; // tile location

    ArrayList<Item> items;


    public Entity(App world) {
        this.world = world;
    }

    public void takeTurn() {

    }

    public void draw() {

    }

    public void move() {

    }

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        
    }

    public void removeItem(Item item) {

    }
}

