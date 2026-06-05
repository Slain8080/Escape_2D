import java.awt.Color;
import java.awt.Graphics;

import static escape2d.Constants.DrawingConstants.*;

// Maptiles are the basic unit of the game, basically everything is a maptile, allowing them to easily 
// change states on the map and fond each other using a cartesian coordinate system
public abstract class MapTile { 
    
    protected Map world; // world to tie it back to app (mapTiles belong to the map ehich belongs to app)
    protected int x, y; // position values
    protected boolean isValid; // can be moved onto

    public MapTile(Map world, int x, int y) {
        this.world = world;
        this.x = x;
        this.y = y;

        isValid = true;
    }

    public void draw(Graphics g) { // needs to be drawn
        
    }

    public void take() {} // for player and enemies
    public void takeTurn() {} // for items
    public void use() {} // for items

    public int getX() { // getter for finding the tile
        return x;
    }
    public int getY() { // getter for finding the tile
        return y;
    }

    public static void drawTile(Graphics g, int x, int y, Color colour) { // draws a tile of a given color at the tiles coordinates
        g.setColor(colour);
        g.fillRect (Constants.DrawingConstants.borderThickness + x * Constants.DrawingConstants.tileSize,
                    Constants.DrawingConstants.borderThickness + y * Constants.DrawingConstants.tileSize,
                    Constants.DrawingConstants.tileSize, 
                    Constants.DrawingConstants.tileSize
                   );
    }
}
