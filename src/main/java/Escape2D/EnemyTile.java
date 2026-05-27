package Escape2D;

public abstract class EnemyTile extends MapTile {

    protected int hitPoints;
    protected int damage;
    protected int moveSpeed;
    protected int range;

    public EnemyTile(Map map, int x, int y) {
        super(map, x, y);
    }

    public void takeTurn() {
        if (world.app.getPlayer().getDistance(this) > range) {
            move();
        } else {
            attack();
        }
    }

    public void attack() {
        world.app.getPlayer().damage(this.damage);
    }

    public void move() {
        for (int i = 1; i <= moveSpeed; i++ ) {
            switch (direction()) {
                case 'U' : {
                    world.tileGrid[y][x] = new EmptyTile(world, x, y);
                    world.tileGrid[--y][x] = this;
                    break;
                } case 'D' : {
                    world.tileGrid[y][x] = new EmptyTile(world, x, y);
                    world.tileGrid[++y][x] = this;
                    break;
                } case 'L' : {
                    world.tileGrid[y][x] = new EmptyTile(world, x, y);
                    world.tileGrid[y][--x] = this;
                    break;
                } case 'R' : {
                    world.tileGrid[y][x] = new EmptyTile(world, x, y);
                    world.tileGrid[y][++x] = this;
                    break;
                } 
            }
        }
    }
    
    public char direction() {
        PlayerTile player = world.app.getPlayer();
        char dir ='N';

        int dy = this.y - player.y;
        int dx = this.x - player.x;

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