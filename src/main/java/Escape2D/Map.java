package Escape2D;

import java.util.ArrayList;
import java.util.Random;

import Escape2D.Constants.DrawingConstants;

public class Map {

    App world; 
    Random random;
    MapTile[][] tileGrid;

    public Map(App app, long seed) {
        world = app;
        random = new Random(seed);
        tileGrid = new MapTile[DrawingConstants.windowWidth / DrawingConstants.tileSize][DrawingConstants.windowHeight / DrawingConstants.tileSize];

        fillTiles();
    }

    private void fillTiles() {
        // using seed

        // 1.
        // Generates N points, draws a path from a designated starting point to the closest,
        // then the next, next etc until it gets to the last, draws from there to the end point
        // then it fills the rest of the tiles in based off proximity to the path

        int n = random.nextInt(10); // maximum 10 points to make the path
        ArrayList<int[]> keyPoints = new ArrayList();
        for (int points = 0; points < n; points ++) {
            int[] point = new int[3];
            point[0] = random.nextInt(30);
            point[1] = random.nextInt(20);
            point[2] = (int)Math.sqrt(point[0] * point[0] + point[1] * point[1]);
 
            if(!keyPoints.contains(point))
                keyPoints.add(point); // will not add duplicates
        }

        // Sort by distance
        

        // 2. Uses Djikstra's algorithm? O(n^3)...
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
