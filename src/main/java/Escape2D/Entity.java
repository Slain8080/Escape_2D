package Escape2D;

public abstract class Entity {
    double hitPoints;
    int moveSpeed;

    int xPos, yPos; // tile location

    public void takeTurn() {

    }

    public void move() {

    }

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        
    }
}

