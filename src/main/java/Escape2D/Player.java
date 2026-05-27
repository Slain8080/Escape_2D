package Escape2D;

import java.util.ArrayList;

import Escape2D.Constants.PlayerConstants;

public class Player {

    protected App app;

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    protected int xPos, yPos; // tile location

    protected ArrayList<ItemTile> items;

    public Player(App app, int x, int y) {

        this.app = app;
        this.xPos = x;
        this.yPos = y;

        this.hitPoints = PlayerConstants.baseHealth;
        this.damage = PlayerConstants.baseDamage;
        this.moveSpeed = PlayerConstants.baseSpeed;
    }
    public void removeItem(ItemTile item) {
        items.remove(item);
    }

    public void takeTurn() 
    {
        
    }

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

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        if(hitPoints <= 0) {
            app.resetGame();
        }    
    }
}
