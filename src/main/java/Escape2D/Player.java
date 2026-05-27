package Escape2D;

import java.util.ArrayList;

import Escape2D.Constants.PlayerConstants;

public class Player {

    protected App world;

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    protected int xPos, yPos; // tile location

    protected ArrayList<Item> items;

    public Player(App world, int x, int y) {
        super(world, x, y);
        this.hitPoints = PlayerConstants.baseHealth;
        this.damage = PlayerConstants.baseDamage;
        this.moveSpeed = PlayerConstants.baseSpeed;
    }
    public void removeItem(Item item) {
        items.remove(item);
    }
    public void damage(int dmg) {
        this.hitPoints -= dmg;
    }
    public void takeTurn() 
    {
        
    }


    @Override
    public void move(int x,int y) {
        
    }
    public void draw() {

    }
    
    public double getDistance(EnemyTile enemy)
    {
        int dx = enemy.getX()-this.xPos;
        int dy = enemy.getY()-this.yPos;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public double getDistance(int x,int y)
    {
        int dx = x-this.xPos;
        int dy = y-this.yPos;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    @Override
    public void damage(int dmg) {
        super.damage(dmg);
        if(hitPoints <= 0) {
            world.resetGame();
        }    
    }
}
