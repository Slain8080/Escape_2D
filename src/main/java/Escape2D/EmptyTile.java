package escape2d;

import java.awt.*;

public class EmptyTile extends MapTile { // the floor, an empty tile on the map
    public EmptyTile(Map world, int x, int y) {
        super(world, x, y);
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, this.x, this.y, Color.DARK_GRAY); // overrides drawing to change its colour
    }
}
