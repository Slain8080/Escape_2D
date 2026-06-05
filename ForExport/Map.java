
import java.util.ArrayList;
import java.util.Random;

public class Map { 
    // creates and stores a large grid of tiles that servers as the map. Basically respomsible for creatiing 
    // everything in the game. It is randomly generated using the seeded random function 

    // (0, 0) (1, 0) (2, 0) (3, 0) ... (30, 0)
    // (0, 1) (1, 1) (2, 1) (3, 1) ... (30, 1)
    // (0, 2) (1, 2) (2, 2) (3, 2) ... (30, 2)
    // (0, 3) (1, 3) (2, 3) (3, 3) ... (30, 3)
    // ...
    // (0, 20) (1, 20) (2, 20) (3, 20) ... (30, 20)

    App app; 
    Random random;
    MapTile[][] tileGrid;
    Point startTile, endTile;

    public Map(App app, long seed) {
        this.app = app;
        random = new Random(seed);
        tileGrid = new MapTile[Constants.DrawingConstants.windowHeight / Constants.DrawingConstants.tileSize]
                              [Constants.DrawingConstants.windowWidth / Constants.DrawingConstants.tileSize];
        // y rows of x length

        // Generates N points, draws a path from a designated starting point to the closest,
        // then the next, next etc until it gets to the last, and then it
        // fills the rest of the tiles in based off proximity to the path

        int n = random.nextInt(5) + 5; // the number of points on the path for this map, max 10, min 5. 
        ArrayList<Point> keyPoints = new ArrayList<>(); // the keypoints are stored for generating the rest of the map around them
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

        // bubble sort by Y, from top to bottom, so we can generate row by row
        for (int i = 0; i < n; i ++) {
            for (int j = 1; j < n - i; j++) {
                if (keyPoints.get(j - 1).y > keyPoints.get(j).y) {
                    Point temp = keyPoints.get(j);
                    keyPoints.set(j, keyPoints.get(j - 1));
                    keyPoints.set(j - 1, temp);
                }
            }
        } 

        startTile = keyPoints.get(0); // saves start tile info for later, to place the player there
        endTile = keyPoints.get(n - 1); // saves this so it can make the end tile an EndTile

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
                    Point point = new Point(x, y); // just to make it a bit more legible
                    double dist = distFromLine(oldPoint, newPoint, point); // – according to how far it is from the path

                    if (x == 0 || x == tileGrid[y].length - 1 || y == 0 || y == tileGrid.length - 1) {
                        tileGrid[y][x] = new WallTile(this, x, y); // guarantee walls around the map
                    }
                    else if (x == keyPoints.get(keyPoints.size() - 1).x && y == keyPoints.get(keyPoints.size() - 1).y) {
                        tileGrid[y][x] = new EndTile(this, x, y);
                    } else if (dist < 2) {
                        tileGrid[y][x] = new EmptyTile(this, x, y); // guarantee a reasonably clear path through
                    } else if (dist < 12) {
                        double roll = random.nextDouble();
                        if (roll < 0.05 * (1.0 / 3.0)) { // chance to be a Fast
                            tileGrid[y][x] = new FastTile(this, x, y);
                        } else if (roll < 0.05 * (2.0 / 3.0)) {  // Chance to be a Ranged
                            tileGrid[y][x] = new RangedTile(this, x, y);
                        } else if (roll < 0.05 * (3.0 / 3.0)) {  // Chance to be a Piercer
                            tileGrid[y][x] = new PiercerTile(this, x, y);
                        } else if (roll < (0.05) + (0.010 * (1.0 / 2.0))) { // Chance to be an item 
                            tileGrid[y][x] = new FoodTile(this, x, y);
                        } else if (roll < (0.05) + (0.010 * (2.0 / 2.0))) { // Chance to be an item 
                            tileGrid[y][x] = new ShieldTile(this, x, y);
                        } else if (roll < 0.30) { // Chance to be a wall
                            tileGrid[y][x] = new WallTile(this, x, y);
                        } else {
                            tileGrid[y][x] = new EmptyTile(this, x, y);
                        }  
                    }
                    else { // have walls bounding path 
                        tileGrid[y][x] = new WallTile(this, x, y);
                    }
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

        return numerator / denominator; 
    } 
    public static double distFromLine(Point a, Point b, Point c) {
        double numerator = Math.abs(a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y));
        double denominator = Math.sqrt(((b.x - a.x) * (b.x - a.x) + (b.y - a.y) * (b.y - a.y)));

        return numerator / denominator;
    }
}

