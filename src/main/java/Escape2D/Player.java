package Escape2D;

import Escape2D.Constants.PlayerConstants;

public class Player extends Entity {

    public Player(App app) {
        super(app);
        this.hitPoints = PlayerConstants.baseHealth;
        this.damage = PlayerConstants.baseDamage;
        this.moveSpeed = PlayerConstants.baseSpeed;
    }


    @Override
    public void takeTurn() {
        
    }

    @Override
    public void move() {

    }

}
