package Escape2D;

import java.util.ArrayList;
import java.util.Random;

import Escape2D.Constants.DrawingConstants;
import Escape2D.Constants.DrawingConstants.TileType;

public class Map {

    App world; 
    Random random;
    MapTile[][] tileGrid;
    Point startTile, endTile;

    public Map(App app, long seed) {
        world = app;
        random = new Random(seed);
        tileGrid = new MapTile[DrawingConstants.windowHeight / DrawingConstants.tileSize][DrawingConstants.windowWidth / DrawingConstants.tileSize];
        // y rows of x length

        // Generates N points, draws a path from a designated starting point to the closest,
        // then the next, next etc until it gets to the last, and then it
        // fills the rest of the tiles in based off proximity to the path

        int n = random.nextInt(5) + 5; // the number of points on the path for this map, max 10, min 5. 
        ArrayList<Point> keyPoints = new ArrayList();
        for (int pointID = 0; pointID < n; pointID ++) {
            Point pt = new Point(random.nextInt((int)(tileGrid[0].length * 0.70)) + 3, random.nextInt((int)(tileGrid.length * 0.70)) + 3); // avoids edges
            
            boolean add = true;
            if (!keyPoints.isEmpty()) {
                for (Point p : keyPoints) { // never runs when there is nothing in it
                    if (pt.equals(p)) { // as long as its not a duplicate, add it
                        add = false;
                        break;
                    }
                } // need this for later line math so dont get div by zero. 
            }
            if (add) {
                keyPoints.add(pt);
            }
        } 

        n = keyPoints.size(); // avoid issues arising from removal of duplicate points

        // bubble sort by Y, from top to bottom (no turns in the path, but works)
        for (int i = 0; i < n; i ++) {
            for (int j = 1; j < n - i; j++) {
                if (keyPoints.get(j - 1).y > keyPoints.get(j).y) {
                    Point temp = keyPoints.get(j);
                    keyPoints.set(j, keyPoints.get(j - 1));
                    keyPoints.set(j - 1, temp);
                }
            }
        } 

        startTile = keyPoints.get(0);
        endTile = keyPoints.get(n - 1);

        // Setting Array of MapTile types
        for (int i = 1; i < keyPoints.size(); i++) { 
            Point oldPoint = keyPoints.get(i - 1);
            Point newPoint = keyPoints.get(i);

            int startY = oldPoint.y, endY = newPoint.y; // make sure it hits all the tiles

            if (i == 1) {
                startY = 0;
            } else if (i == keyPoints.size() - 1) {
                endY = tileGrid.length;
            }

            for (int y = startY; y < endY; y++) { // for each set of rows from keyPoint to keyPoint – 
                for (int x = 0; x < tileGrid[y].length; x++) { // – fill each tile –
                    Point point = new Point(x, y);
                    TileType type;
                    double dist = distFromLine(oldPoint, newPoint, point); // – according to how far it is from the path

                    if (x == 0 || x == tileGrid[y].length - 1 || y == 0 || y == tileGrid.length - 1) {
                        type = TileType.WALL; // make sure there are walls around the map
                    }
                    else if (dist < 2) {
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
                    }

                    tileGrid[y][x] = new MapTile(world, type, x, y);
                }
            }
        } 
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

        return numerator / denominator; // 1 line solution seems pretty good // TODO Use vector math 
    } 
    public static double distFromLine(Point a, Point b, Point c) {
        double numerator = Math.abs(a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y));
        double denominator = Math.sqrt(((b.x - a.x) * (b.x - a.x) + (b.y - a.y) * (b.y - a.y)));

        return numerator / denominator;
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

