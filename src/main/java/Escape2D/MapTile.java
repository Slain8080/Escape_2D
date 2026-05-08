package Escape2D;

import java.awt.Color;
import java.awt.Graphics;

import Escape2D.Constants.DrawingConstants.*;
import Escape2D.Constants.DrawingConstants.TileType;

public class MapTile {
    
    public TileType type;

    public MapTile(int tileRow, int tileColumn) {
        double twiceDist = Math.sqrt(tileRow * tileRow + tileColumn + tileColumn) * 2;
        int f = Math.min(4, Math.max(1, (int)(((Math.pow(twiceDist, 2) / 222 + (Math.random() - 0.5) * (twiceDist/15))) / 2))) - 1;
        // f = dist^2 / 222 +- [0 to dist / 15] as an integer bounded to [0, 0], twiceDist eR[0, 36]
        // f < 1 = empty
        // 1 <= f < 2 = enemy
        // 2 <= f < 3 = item
        // f >= 3 = wall

        this.type = TileType.values()[f]; 
    }

    public void draw(Graphics g) {
        switch (type) {
            case EMPTY : {
                g.setColor(Color.BLACK);
                // g.fillRect(hozScreenBound + );
                break;
            }
            case ENEMY : {

                break;
            }
            case ITEM : {

                break;
            }
            case WALL : {

                break;
            }
            default : {
                System.out.println("Error in MapTile Drawing"); 
                break; 
            }
        }
    }
}
