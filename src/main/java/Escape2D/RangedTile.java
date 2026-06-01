package src.main.java.escape2d;

import java.awt.*;
import static src.main.java.escape2d.Constants.EnemyConstants.*;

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
