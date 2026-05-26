package Escape2D;

import Escape2D.Constants.EnemyConstants;

public class Fast extends Enemy
{
    public Fast(App app)
    {
        super(app);
        this.hitPoints = EnemyConstants.fastHealth;
        this.damage = EnemyConstants.fastDamage;
        this.moveSpeed = EnemyConstants.fastMove;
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
            p.damage(this.damage);
        }
    }
}
