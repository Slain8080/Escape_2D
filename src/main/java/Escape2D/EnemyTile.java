package Escape2D;

import java.awt.Graphics;

public abstract class EnemyTile extends MapTile {

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    public EnemyTile(Map map, int x, int y) {
        super(map, x, y);
    }

    public void takeTurn() {

    }

    @Override
    public void draw(Graphics g) {

    }
    
    public void move() {

    }
    
    
    public char direction(EnemyTile enemy)
    {
        Player player = world.app.getPlayer();
        char dir ='a';
        double dist = player.getDistance(this);
        double up = player.getDistance(x,y-1);
        double down = player.getDistance(x,y+1);
        double left = player.getDistance(x-1,y);
        double right = player.getDistance(x+1,y);

        if(dist - up > dist-down && dist-up>dist-left && dist - up > dist-right)
        {
            dir='U';
        }
        if(dist-down>dist-up && dist-down>dist-left && dist-down>dist-right)
        {
            dir='D';
        }
        if(dist-left>dist-down && dist-left>dist-up && dist-left>dist-right)
        {
            dir='L';
        }
        if(dist-right>dist-down && dist-right>dist-left && dist-right>dist-up)
        {
            dir='R';
        }
        return dir;
    }
}