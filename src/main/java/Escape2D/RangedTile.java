package Escape2D;

import java.awt.*;
import static Escape2D.Constants.EnemyConstants.*;

public class RangedTile extends EnemyTile
{
    public RangedTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = rangeDamage;
        this.moveSpeed = rangeMove;
    }
    @Override
    public void move()
    {
        
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.MAGENTA);
    }

    @Override
    public void takeTurn() {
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
        //     p.damage(this.damage/*_67*/);
        // }
    }
}


















//67 Courtesy of Lucas Thomas