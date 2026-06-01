package Escape2D;

import java.awt.*;
import Escape2D.Constants.EnemyConstants;

public class FastTile extends EnemyTile
{
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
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
        if(world.app.getPlayer().getDistance(this)>1)
        {
            move();
        }else if(world.app.getPlayer().getDistance(this)==1)
        {
            world.app.getPlayer().damage(1);
        }
    }
}
