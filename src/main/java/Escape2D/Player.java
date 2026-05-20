package Escape2D;

import Escape2D.Constants.PlayerConstants;

public class Player extends Entity {

    public Player(App app, int x, int y) {
        super(app, x, y);
        this.hitPoints = PlayerConstants.baseHealth;
        this.damage = PlayerConstants.baseDamage;
        this.moveSpeed = PlayerConstants.baseSpeed;
    }


    @Override
    public void takeTurn() {
        
    }

    @Override
    public void move(int x,int y) {

    }
    public double getDistance(Entity enemy)
    {
        return Math.sqrt(Math.pow((enemy.getX()-this.xPos),2)+Math.pow((enemy.getY()-this.yPos),2));
    }
    public double getDistance(int x,int y)
    {
        return Math.sqrt(Math.pow((x-this.xPos),2)+Math.pow((y-this.yPos),2));
    }
}
