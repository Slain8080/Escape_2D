package Escape2D;

import java.awt.*;
import Escape2D.Constants.EnemyConstants;

public class FastTile extends EnemyTile
{
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.hitPoints = EnemyConstants.fastHealth;
        this.damage = EnemyConstants.fastDamage;
        this.moveSpeed = EnemyConstants.fastMove;
    }

    @Override
    public void move()
    {
        // probably just super.move(); super.move();
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.PINK);
    }

    @Override
    public void takeTurn()
    {
        // char d=super.direction(this);
        // switch(d)
        // {
        //     case 'U':
        //     this.move(0,1);
        //     break;
        //     case 'D':
        //     this.move(0,-1);
        //     break;
        //     case 'L':
        //     this.move(-1,0);
        //     break;
        //     case 'R':
        //     this.move(1,0);
        //     break;
        // }
        // Player p=world.getPlayer();
        // if(p.getDistance(this)<=2)
        // {
        //     p.damage(this.damage);
        // }
    }
}
