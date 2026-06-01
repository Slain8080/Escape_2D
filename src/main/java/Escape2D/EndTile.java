package src.main.java.escape2d;

import java.awt.*;

public class EndTile extends MapTile {
    public EndTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.YELLOW);
    }
}
