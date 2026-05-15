package Escape2D.Enemies;

import Escape2D.App;
import Escape2D.Entity;
import Escape2D.Player;
import Escape2D.Player.*;

public abstract class Enemy extends Entity {

    public Enemy(App world) {
        super(world);
    }
    
    public char direction(Enemy enemy)
    {
        Player p=world.getPlayer();
        char d='a';
        double dist=p.getDistance(this);
        double up=p.getDistance(this.getX(),this.getY()-1);
        double down=p.getDistance(this.getX(),this.getY()+1);
        double left=p.getDistance(this.getX()-1,this.getY());
        double right=p.getDistance(this.getX()+1,this.getY());
        if(dist-up>dist-down && dist-up>dist-left && dist-up>dist-right)
        {
            d='U';
        }
        if(dist-down>dist-up && dist-down>dist-left && dist-down>dist-right)
        {
            d='D';
        }
        if(dist-left>dist-down && dist-left>dist-up && dist-left>dist-right)
        {
            d='L';
        }
        if(dist-right>dist-down && dist-right>dist-left && dist-right>dist-up)
        {
            d='R';
        }
        return d;
    }
}