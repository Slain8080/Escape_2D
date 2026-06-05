
import java.awt.*;
import static escape2d.Constants.EnemyConstants.*;

public class FastTile extends EnemyTile { // our first enemy class! It moves twice
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = fastDamage;
        this.moveSpeed = fastMove;
    }

    @Override
    public void draw(Graphics g) { // draws in pink
        drawTile(g, x, y, Color.PINK);
    }
}
