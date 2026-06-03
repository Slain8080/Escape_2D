import java.awt.Color;
import java.awt.Graphics;

public abstract class MapTile { 
    
    protected Map world;
    protected int x, y;
    protected boolean isValid;

    public MapTile(Map world, int x, int y) {
        this.world = world;
        this.x = x;
        this.y = y;

        isValid = true;
    }

    public void draw(Graphics g) {
        
    }

    public void take() {} // for player and enemies
    public void takeTurn() {} // for items
    public void use() {} // for items

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    public void drawTile(Graphics g, int x, int y, Color colour) {
        g.setColor(colour);
        g.fillRect (DrawingConstants.borderThickness + x * DrawingConstants.tileSize,
                    DrawingConstants.borderThickness + y * DrawingConstants.tileSize,
                    DrawingConstants.tileSize, 
                    DrawingConstants.tileSize
                   );
    }
}
