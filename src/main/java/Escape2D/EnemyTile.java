package Escape2D;

public abstract class EnemyTile extends MapTile {

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;

    public EnemyTile(Map map, int x, int y) {
        super(map, x, y);
    }

    public void takeTurn() 
    {

    }

    public void move() {
        switch (direction()) {
            case 'U' : {
                world.tileGrid[y][x] = new EmptyTile(world, x, y);
                world.tileGrid[y --][x] = this;
                break;
            } case 'D' : {
                world.tileGrid[y][x] = new EmptyTile(world, x, y);
                world.tileGrid[y ++][x] = this;
                break;
            } case 'L' : {
                world.tileGrid[y][x] = new EmptyTile(world, x, y);
                world.tileGrid[y][x --] = this;
                break;
            } case 'R' : {
                world.tileGrid[y][x] = new EmptyTile(world, x, y);
                world.tileGrid[y][x ++] = this;
                break;
            }
        }
    }
    
    public char direction() {
        Player player = world.app.getPlayer();
        char dir ='a';

        int dy = this.y - player.yPos;
        int dx = this.x - player.xPos;

        // X X P
        // X E X
        // X X X
        // dy = 1 : Move Up 
        // dx = -1 : Move Right

        if (dy >= dx) {
            if(dy > 0) {
                dir='U';
            } else if(dy < 0) {
                dir='D';
            }
        } else if (dx > dy) {
            if(dx > 0) {
                dir='L';
            } if(dx < 0) {
                dir='R';
            }
        }
        return dir;
    }
}