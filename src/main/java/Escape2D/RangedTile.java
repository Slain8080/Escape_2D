package escape2d;

import java.awt.*;
import static escape2d.Constants.EnemyConstants.*;

public class RangedTile extends EnemyTile // this enemy has 2 range, making it impossible to avoid taking damage, you must flee these
{
    public RangedTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = rangeDamage;
        this.moveSpeed = rangeMove;
        this.range = 2;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.MAGENTA); // overrides drawing to change its colour
    }
}