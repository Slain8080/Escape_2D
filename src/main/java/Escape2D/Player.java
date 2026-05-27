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

    public Player(App app) {
        this.world=app;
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
    public void move(int x,int y){

    }
    public void draw() {

    }
    
    public double getDistance(EnemyTile enemy)
    {
        return Math.sqrt(Math.pow((enemy.getX()-this.xPos),2)+Math.pow((enemy.getY()-this.yPos),2));
    }
    public double getDistance(int x,int y)
    {
        return Math.sqrt(Math.pow((x-this.xPos),2)+Math.pow((y-this.yPos),2));
    }
}
