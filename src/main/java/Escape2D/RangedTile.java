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
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.MAGENTA);
    }
}


















//67 Courtesy of Lucas Thomas