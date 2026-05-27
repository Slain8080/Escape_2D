package Escape2D;

import Escape2D.Constants.PlayerConstants;

public class Player extends Entity {

    public Player(App world, int x, int y) {
        super(world, x, y);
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
