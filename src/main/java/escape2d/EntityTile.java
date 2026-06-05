package escape2d;

public abstract class EntityTile extends MapTile { 
    // Entities are the player and Enemy, which both move. So I put the move function here and not much else, but a few other shared variables

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed; // how any times it moves 

    public EntityTile(Map map, int x, int y) {
        super(map, x, y);
    }

    public void die() { } // useful for both enemies and players, but empty for this abstract class

    /*
    Multifunctional method that simultaneously checks movement validity, carries out the movement actions, 
    and calls to reset level when appropriate. This function uses the boolean operator instanceof to check if 
    the object of an extending class is a player or enemy to adjust behaviours around certain tiles (items, the endTile)
    */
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

        if (newY < 0 || newY >= world.tileGrid.length || newX < 0 || newX >= world.tileGrid[0].length) { // make sure its in the grid
            return false;
        }

        MapTile target = world.tileGrid[newY][newX];
        if (!target.isValid) { // make sure its not a wall
            return false;
        }

        if (target instanceof EndTile) { // https://www.w3schools.com/java/ref_keyword_instanceof.asp
            if (this instanceof EnemyTile) { } 
            if (this instanceof PlayerTile) {
                world.app.resetLevel();
                world.app.setPlaying(false);
            }
            return false; // make sure enemies dont delete the end tile, and dont move after reset
        }

        if (target instanceof EnemyTile) {
            ((EnemyTile)target).die(); // make sure to remove enemies that get attacked moved onto)
        }
        
        if (this instanceof PlayerTile) {
            target.take(); // take the tile (only does anything if its an item)
        }
        
        world.tileGrid[oldY][oldX] = new EmptyTile(world, oldX, oldY); // replace old tile

        x = newX;
        y = newY;
        world.tileGrid[newY][newX] = this; // move to new tile
        return true;
    }
}
