package escape2d;

import java.awt.*;

public class EndTile extends MapTile { // the final tile, a dofferent colour and is useful for movement logic. 
    public EndTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.YELLOW); // overrides drawing to change its colour
    }
}
