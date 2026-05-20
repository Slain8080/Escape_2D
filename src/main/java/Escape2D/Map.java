package Escape2D;

import java.util.ArrayList;
import java.util.Random;

import Escape2D.Constants.DrawingConstants;
import Escape2D.Constants.DrawingConstants.TileType;

public class Map {

    App world; 
    Random random;
    MapTile[][] tileGrid;

    public Map(App app, long seed) {
        world = app;
        random = new Random(seed);
        tileGrid = new MapTile[DrawingConstants.windowWidth / DrawingConstants.tileSize][DrawingConstants.windowHeight / DrawingConstants.tileSize];

        // FILLING MAP TILES

        // 1.
        // Generates N points, draws a path from a designated starting point to the closest,
        // then the next, next etc until it gets to the last, and then it
        // fills the rest of the tiles in based off proximity to the path

        int n = random.nextInt(10); // maximum 10 points to make the path
        ArrayList<int[]> keyPoints = new ArrayList();
        for (int pointID = 0; pointID < n; pointID ++) {
            int x = random.nextInt(30 - 6) + 3; // not on the edge
            int y = random.nextInt(20 - 6) + 3; // not on the edge
            int d = (int)Math.sqrt(x * x + y * y);
            
            boolean add = true;
            if (!keyPoints.isEmpty()) {
                for (int[] p : keyPoints) { // never runs when there is nothing in it
                    if (p[0] == x && p[1] == y) { // as long as its not a duplicate, add it
                        add = false;
                        break;
                    }
                } // need this for later line math so dont get div by zero. 
            }
            if (add) {
                int[] point = {x, y, d};
                keyPoints.add(point);
            }
        } // TODO make use seed

        // Sort by distance // TODO SORTING BY Y NOT DISTANCE!!!
        for (int i = 0; i < n; i ++) {
            for (int j = 1; j < n - i; j++) {
                if (keyPoints.get(j - 1)[2] > keyPoints.get(j)[2]) {
                    int[] temp = keyPoints.get(j);
                    keyPoints.set(j, keyPoints.get(j - 1));
                    keyPoints.set(j - 1, temp);
                }
            }
        } // selection sort

        // Setting Array of MapTile types
        for (int i = 1; i < keyPoints.size(); i++) { 
            int oldX = keyPoints.get(i - 1)[0], oldY = keyPoints.get(i - 1)[1];
            int newX = keyPoints.get(i)[0], newY = keyPoints.get(i)[1];

            for (int y = oldY; y < newY; y++) { // for each set of rows from keyPoint to keyPoint –
                for (int x = 0; x < tileGrid[y].length; x++) { // – fill each tile –
                    
                    TileType type;
                    double dist = distFromLine(oldX, oldY, newX, newY, x, y); // – according to how far it is from the path

                    if (x == 1 || x == 30 || y == 1 || y == 20) {
                        type = TileType.WALL; // make sure there are walls around the map
                    }
                    else if (dist < 7) {
                        type = TileType.EMPTY; // guarantee a reasonably clear path through
                    } else if (dist < 12) {
                        double roll = random.nextDouble();
                        if (roll < 0.05 * (1 / 2)) { // chance to be a Fast
                            type = TileType.FAST;
                        }
                        else if (roll < 0.05 * (2 / 2)) {  // Chance to be a Ranged
                            type = TileType.RANGED;
                        }
                        else if (roll < 0.10) // Chance to be an item
                            type = TileType.ITEM;
                        else if (roll < 0.15) // Chance to be a wall
                            type = TileType.WALL;
                        else 
                            type = TileType.EMPTY;
                    }
                    else { // have walls bounding path 
                        type = TileType.WALL; 
                        // TODO: Make path care about closeness to array edge
                    }

                    tileGrid[y][x] = new MapTile(world, type, x, y);
                }
            }
        } // please please work
    }

    /*Finds how far point C is from Line AB using geometry*/
    public static double distFromLine(int ax, int ay, int bx, int by, int cx, int cy) {
        // create a trinagle with vertices A, B and C, then rearrange Area = Base * Height / 2 
        // to find the height: how far C is from the other side (the line AB)

        // https://www.omnicalculator.com/math/area-triangle-coordinates#formula-for-area-of-triangle-with-vertices
        // Area = 0.5 * Math.abs(ax * (by - cy) + bx * (cy - ay) + cx * (ay - by))
        // Area = 0.5 * H * B
        // 2 * (0.5 * Math.abs(ax * (by - cy) + bx * (cy - ay) + cx * (ay - by))) = (dist(C, AB) * (B - A))
        // dist(C, AB) = (Math.abs(ax * (by - cy) + bx * (cy - ay) + cx * (ay - by))) / ([bx, by] - [ax, ay])
        // dist(C, AB) = (Math.abs(ax * (by - cy) + bx * (cy - ay) + cx * (ay - by))) / Math.sqrt(((bx - ax) * (bx - ax) + (by - ay) * (by - ay)));

        double numerator /* 2xArea */ = Math.abs(ax * (by - cy) + bx * (cy - ay) + cx * (ay - by));
        double denominator /* Base Length */ = Math.sqrt(((bx - ax) * (bx - ax) + (by - ay) * (by - ay)));

        return numerator / denominator; // 1 line solution seems pretty good
    }

    // Prev Method: if(AC + CB == AB) return true;
    // https://stackoverflow.com/questions/17692922/check-whether-a-point-x-y-is-on-the-line-between-two-other-points 
    // double AB = Math.sqrt((bx - ax) * (bx - ax) + (by - ay) * (by - ay));
    // double AC = Math.sqrt((cx - ax) * (cx - ax) + (cy - ay) * (cy - ay));
    // double CB = Math.sqrt((bx - cx) * (bx - cx) + (by - cy) * (by - cy));

    // double error = Math.abs((AC + CB) - AB);
    // if(error < 2)
    //     return true;
    // return false;
    // surely there is a better way to do this

}
