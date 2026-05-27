package Escape2D;

import java.awt.Graphics;
import java.awt.*;

public class EmptyTile extends MapTile {
    public EmptyTile(Map world, int x, int y) {
        super(world, x, y);
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, this.x, this.y, Color.DARK_GRAY);
    }
}
