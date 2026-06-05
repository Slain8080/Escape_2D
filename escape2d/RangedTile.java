
import java.awt.*;

public class RangedTile extends EnemyTile
{
    public RangedTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = Constants.rangeDamage;
        this.moveSpeed =Constants.rangeMove;
        this.range = 2;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.MAGENTA);
    }
}


















//67 Courtesy of Lucas Thomas
