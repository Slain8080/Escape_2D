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
        if(world.app.getPlayer().getDistance(this)>2)
        {
            move();
        }else if(world.app.getPlayer().getDistance(this)==2 || world.app.getPlayer().getDistance(this)==1)
        {
            world.app.getPlayer().damage(1);
        }
    }
}


















//67 Courtesy of Lucas Thomas
// putting the 'L' in Lucas Thomas