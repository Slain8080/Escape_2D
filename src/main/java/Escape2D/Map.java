package Escape2D;

import Escape2D.Constants.DrawingConstants;

public class Map {

    App world; 
    
    long seed;
    
    MapTile[][] tileGrid;

    public Map(App app, long seed) {
        world = app;
        this.seed = seed;
        tileGrid = new MapTile[DrawingConstants.windowWidth / DrawingConstants.tileSize][DrawingConstants.windowHeight / DrawingConstants.tileSize];

        fillTiles();
    }

    private void fillTiles() {
        // using seed

        // 1.
        // Generates N points, draws a path from a designated starting point to the closest,
        // then the next, next etc until it gets to the last, draws from there to the end point
        // then it fills the rest of the tiles in based off proximity to the path

        int n = 

        // 2. Uses Djikstra's algorithm...whetever that is
        // 
    }

    private void fillTile(int tileRow, int tileColumn) {
        /* LOGIC 
        * Tile type is chosen based on how far it is from the center 
        * This means the walls should on average approxiamte a circle
        * (Some randomness will be induced to make rooms unique)
        * Input the next tile from this function if not last index
        */ 

        tileGrid[tileRow][tileColumn] = new MapTile(tileRow, tileColumn);
    }
}
