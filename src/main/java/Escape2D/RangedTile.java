package escape2d;

import java.awt.*;
import static escape2d.Constants.EnemyConstants.*;

public class RangedTile extends EnemyTile
{
    public RangedTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = rangeDamage;
        this.moveSpeed = rangeMove;
        this.range = 2;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.MAGENTA);
    }
}


















//67 Courtesy of Lucas Thomas
// putting the 'L' in Lucas Thomas