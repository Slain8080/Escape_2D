package escape2d;

import java.awt.*;

public class WallTile extends MapTile { // wall tiles block movement, disallowing the edge of the grid, and creating more unique maps
    public WallTile(Map world, int x, int y) {
        super(world, x, y);
        isValid = false; // it is not a valid tile for movement
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, this.x, this.y, Color.LIGHT_GRAY); // overrides drawing to change its colour
    }
}
