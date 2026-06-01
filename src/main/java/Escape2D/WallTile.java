package src.main.java.escape2d;

import java.awt.Graphics;
import java.awt.*;

public class WallTile extends MapTile {
    public WallTile(Map world, int x, int y) {
        super(world, x, y);
        isValid = false;
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, this.x, this.y, Color.LIGHT_GRAY);
    }
}
