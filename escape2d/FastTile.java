
import java.awt.*;

public class FastTile extends EnemyTile { // our first enemy class! It moves twice
    public FastTile(Map map, int x, int y) {
        super(map, x, y);
        this.damage = Constants.fastDamage;
        this.moveSpeed = Constants.fastMove;
    }

    @Override
    public void draw(Graphics g) { // draws in pink
        drawTile(g, x, y, Color.PINK);
    }
}
