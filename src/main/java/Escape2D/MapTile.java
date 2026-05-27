package Escape2D;

import java.awt.Color;
import java.awt.Graphics;

import static Escape2D.Constants.DrawingConstants.*;
import Escape2D.Constants.DrawingConstants.TileType;

public class MapTile { 
    
    protected Map world;
    protected int x, y;

    public MapTile(Map world, int x, int y) {
        this.world = world;
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    

    public void drawTile(Graphics g, int x, int y, Color colour) {
        g.setColor(colour);
        g.fillRect (borderThickness + x * tileSize,
                    borderThickness + y * tileSize,
                    tileSize, 
                    tileSize
                   );
    }
}
