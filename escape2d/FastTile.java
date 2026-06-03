
import java.awt.*;

public class FastTile extends EnemyTile
{
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = Constants.fastDamage;
        this.moveSpeed = Constants.fastMove;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.PINK);
    }
}
