package Escape2D;

public class Point {
    public int x;
    public int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean equals(Point aPoint) {
        return this.x == aPoint.x && this.y == aPoint.y;
    }
}