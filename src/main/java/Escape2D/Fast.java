package Escape2D;

import static Escape2D.Constants.EnemyConstants.*;

public class Fast extends Enemy {
    public Fast(App world, int x, int y) {
        super(world, x, y);
        this.damage = fastDamage;
        this.hitPoints = fastHealth;
    }
    
}
