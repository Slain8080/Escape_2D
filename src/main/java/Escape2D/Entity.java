package Escape2D;

import java.awt.Graphics;
import java.util.ArrayList;

public abstract class Entity {

    protected App world;

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    protected int xPos, yPos; // tile location

    protected ArrayList<Item> items;


    public Entity(App world, int x, int y) {
        this.world = world;

        this.xPos = x;
        this.yPos = y;
    }

    public void takeTurn() {

    }

    public void move(int x,int y) {
        xPos += x;
        yPos += y;
    }

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        
    }

    public void removeItem(Item item) {
        items.remove(item);
    }
    public int getX()
    {
        return xPos;
    }
    public int getY()
    {
        return yPos;
    }
}

