package escape2d;

public abstract class EnemyTile extends EntityTile { // abstract EnemyTile class that enemies can extend to make their creation easier. 

    protected int range;
    protected boolean piercingDamgae;

    public EnemyTile(Map map, int x, int y) {
        super(map, x, y);
        world.app.addEnemy(this); // adds it to the list so its takeTurn() gets called
        piercingDamgae = false; // default setting to false
        range = 1;
    }

    @Override
    public void die() { // enemies should be removed when killed
        world.app.removeEnemy(this);
    }

    @Override
    public void takeTurn() { // enemies need to take turns to be interesting
        if (world.app.getPlayer().getDistance(this) > range) {
            for (int i = 1; i <= moveSpeed; i++) {
                move(direction()); 
            }
        } else {
            attack(); 
        }
    }

    public void attack() { // hurt the player
        world.app.getPlayer().damage(this.damage, piercingDamgae);
    }
    
    public char direction() { // computes which direction the enemy should move to approach the character the most rapidly
        PlayerTile player = world.app.getPlayer();
        char dir ='N';

        int dy = this.y - player.y;
        int dx = this.x - player.x;

        // X X P
        // X X X
        // X E X
        // dy = 2 : Move Up (Chosen as 2 > 1)
        // dx = -1 : Move Right

        if (Math.abs(dy) >= Math.abs(dx)) { // does not go around walls, allowing you to outskill fasts!
            if(dy > 0) {
                dir = 'W';
            } else if(dy < 0) {
                dir = 'S';
            }
        } else {
            if(dx > 0) {
                dir = 'A';
            } if(dx < 0) {
                dir = 'D';
            }
        }
        return dir;
    }
}