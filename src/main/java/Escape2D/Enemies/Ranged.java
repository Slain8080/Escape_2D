package Escape2D.Enemies;

import Escape2D.App;
import Escape2D.Constants.EnemyConstants;

public class Ranged extends Enemy
{
    public Ranged(App app) {
        super(app);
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
        }
    }
}