package Escape2D.items;

import Escape2D.Entity;

public abstract class Item {

    Entity owner;

    public Item(Entity owner) {
        this.owner = owner;
    }

    public void use() {
        owner.removeItem(this);
    }

    
}
