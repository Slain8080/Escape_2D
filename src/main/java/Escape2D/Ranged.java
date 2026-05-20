package Escape2D;

import Escape2D.Constants.EnemyConstants;

public class Ranged extends Enemy
{
    public Ranged(App app, int x, int y) {
        super(app, x, y);
        this.hitPoints = EnemyConstants.rangeHealth;
        this.damage = EnemyConstants.rangeDamage;
        this.moveSpeed = EnemyConstants.rangeMove;

        
    }
    public void move()
    {
        
    }
    @Override
    public void takeTurn()
    {
        char d=super.direction(this);
        switch(d)
        {
            case 'U':
            this.move(0,1);
            break;
            case 'D':
            this.move(0,-1);
            break;
            case 'L':
            this.move(-1,0);
            break;
            case 'R':
            this.move(1,0);
            break;
        }
        Player p=world.getPlayer();
        if(p.getDistance(this)<=2)
        {
            p.damage(1);
        }
    }
}