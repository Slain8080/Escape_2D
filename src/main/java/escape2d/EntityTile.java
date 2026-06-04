package escape2d;

public abstract class EntityTile extends MapTile {

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    public EntityTile(Map map, int x, int y) {
        super(map, x, y);
    }

    public void damage(int dmg) {
        this.hitPoints -= dmg;
        if(hitPoints <= 0) {
            die();
        }    
    }

    public void die() { } 

    public boolean move(char dir) {
        int oldX = x;
        int oldY = y;
        int newX = x;
        int newY = y;

        switch (dir) {
            case 'W':
                newY--;
                break;
            case 'S':
                newY++;
                break;
            case 'A':
                newX--;
                break;
            case 'D':
                newX++;
                break;
            default:
                return false;
        }

        if (newY < 0 || newY >= world.tileGrid.length || newX < 0 || newX >= world.tileGrid[0].length) { // make sure its in the array
            return false;
        }

        MapTile target = world.tileGrid[newY][newX];
        if (!target.isValid) { // make sure its not a wall
            return false;
        }
        if (target instanceof EndTile) { // https://www.w3schools.com/java/ref_keyword_instanceof.asp
            if (this instanceof EnemyTile) { } 
            if (this instanceof PlayerTile) {
                world.app.resetGame();
                world.app.setPlaying(false);
            }
            return false; // make sure enemies dont delete the end tile, and dont move after reset
        }

        if (target instanceof EnemyTile) {
            ((EnemyTile)target).die();
        }
        
        if (this instanceof PlayerTile) {
            target.take(); // take the tile (only does anything if its an item)
            System.out.println(this.hitPoints);
        }
        
        world.tileGrid[oldY][oldX] = new EmptyTile(world, oldX, oldY); // replace old tile

        x = newX;
        y = newY;
        world.tileGrid[newY][newX] = this; // move to new tile
        return true;
    }
}
