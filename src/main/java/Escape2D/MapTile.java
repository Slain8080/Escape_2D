package Escape2D;

import java.awt.Color;
import java.awt.Graphics;

import static Escape2D.Constants.DrawingConstants.*;
import Escape2D.Ranged;
import Escape2D.Fast;
import Escape2D.Constants.DrawingConstants.TileType;

public class MapTile { 
    
    private TileType type;
    private final int x, y;

    public MapTile(App world, TileType type, int x, int y) { 
        this.type = type;
        this.x = x;
        this.y = y;

        switch (type) {
            case RANGED : {
                Ranged ranged = new Ranged(world, x, y);
                world.addEnemy(ranged);
                break;
            }
            case FAST : {
                Fast fast = new Fast(world, x, y);
                world.addEnemy(fast);
                break;
            }
        }
    }

    public void draw(Graphics g) {
        switch (type) {
            case END : {
                drawTile(g, x, y, Color.YELLOW);
                break;
            }
            case PLAYER : {
                drawTile(g, x, y, Color.BLUE);
                break;
            }
            case EMPTY : {
                drawTile(g, x, y, Color.BLACK);
                break;
            }
            case FAST : {
                drawTile(g, x, y, Color.RED);
                break;
            }
            case RANGED : {
                drawTile(g, x, y, Color.PINK);
                break;
            }
            case ITEM : {
                drawTile(g, x, y, Color.GREEN);
                break;
            }
            case WALL : {
                drawTile(g, x, y, Color.LIGHT_GRAY);
                break;
            }
            default : {
                System.out.println("Error in MapTile Drawing"); 
                break; 
            }
        }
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
