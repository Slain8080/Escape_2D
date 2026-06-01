package escape2d;

import java.awt.*;
import escape2d.Constants.EnemyConstants;

public class FastTile extends EnemyTile
{
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = EnemyConstants.fastDamage;
        this.moveSpeed = EnemyConstants.fastMove;
        this.range = 1;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.PINK);
    }
}
