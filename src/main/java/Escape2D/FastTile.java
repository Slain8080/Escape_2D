package escape2d;

import java.awt.*;
import escape2d.Constants.EnemyConstants;

public class FastTile extends EnemyTile { // our first enemy class! It moves twice
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = EnemyConstants.fastDamage;
        this.moveSpeed = EnemyConstants.fastMove;
    }

    @Override
    public void draw(Graphics g) { // draws in pink
        drawTile(g, x, y, Color.PINK);
    }
}
