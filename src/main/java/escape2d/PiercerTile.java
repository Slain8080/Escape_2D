package escape2d;

import java.awt.Color;
import java.awt.Graphics;

// this enemy deals damage through shield
public class PiercerTile extends EnemyTile {
    public PiercerTile(Map map, int x, int y) {
        super(map, x, y);

        this.moveSpeed = Constants.EnemyConstants.piercerMove;
        this.damage = Constants.EnemyConstants.piercerDamage;
        piercingDamgae = true;
    }
    
    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.ORANGE); // overrides drawing to change its colour
    }
}
