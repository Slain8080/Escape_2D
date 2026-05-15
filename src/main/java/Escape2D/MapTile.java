package Escape2D;

import java.awt.Color;
import java.awt.Graphics;

import Escape2D.Constants.DrawingConstants.*;
import Escape2D.Constants.DrawingConstants.TileType;

public class MapTile {
    
    public TileType type;

    public MapTile(TileType type) {
        this.type = type;
    }

    public void draw(Graphics g) {
        switch (type) {
            case EMPTY : {
                g.setColor(Color.BLACK);
                //g.fillRect(hozScreenBound);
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
