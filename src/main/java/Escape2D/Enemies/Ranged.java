package Escape2D.Enemies;

import Escape2D.App;
import Escape2D.Constants.EnemyConstants;
import Escape2D.Entity;

public class Ranged extends Entity
{
    public Ranged(App app) {
        super(app);
        this.hitPoints = EnemyConstants.rangeHealth;
        this.damage = EnemyConstants.rangeDamage;
        this.moveSpeed = EnemyConstants.rangeMove;
    }
    @Override
    public void move(int x,int y)
    {
        
    }
    @Override
    public void takeTurn()
    {
        
    }
}