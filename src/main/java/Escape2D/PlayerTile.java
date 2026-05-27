package Escape2D;

import java.util.ArrayList;

import Escape2D.Constants.PlayerConstants;
import java.awt.*;

public class PlayerTile extends MapTile {

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    protected ArrayList<ItemTile> items;

    public PlayerTile(Map map, int x, int y) {

        super(map, x, y);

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

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.BLUE);
    }
    
    public double getDistance(EnemyTile enemy)
    {
        int dx = enemy.getX()-this.x;
        int dy = enemy.getY()-this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public double getDistance(int x,int y)
    {
        int dx = x-this.x;
        int dy = y-this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        if(hitPoints <= 0) {
            world.app.resetGame();
        }    
    }
}
