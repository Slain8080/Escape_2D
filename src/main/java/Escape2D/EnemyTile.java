package escape2d;

public abstract class EnemyTile extends EntityTile {

    protected int range;

    public EnemyTile(Map map, int x, int y) {
        super(map, x, y);

        world.app.addEnemy(this);
    }

    @Override
    public void die() {
        world.app.removeEnemy(this);
    }

    @Override
    public void takeTurn() {
        if (world.app.getPlayer().getDistance(this) > range) {
            move(direction()); // TODO: seems to stop working at some point
        }else if(world.app.getPlayer().getDistance(this)==0)
        {
            this.die();
        } else {
            attack(); 
        }
    }

    public void attack() {
        world.app.getPlayer().damage(this.damage);
    }
    
    public char direction() {
        PlayerTile player = world.app.getPlayer();
        char dir ='N';

        int dy = this.y - player.y;
        int dx = this.x - player.x;

        // X X P
        // X X X
        // X E X
        // dy = 2 : Move Up (Chosen as 2 > 1)
        // dx = -1 : Move Right

        if (Math.abs(dy) >= Math.abs(dx)) {
            if(dy > 0) {
                dir = 'U';
            } else if(dy < 0) {
                dir = 'D';
            }
        } else {
            if(dx > 0) {
                dir = 'L';
            } if(dx < 0) {
                dir = 'R';
            }
        }
        return dir;
    }
}