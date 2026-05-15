package Escape2D;

public abstract class Item {

    Entity owner;

    public Item(Entity owner) {
        this.owner = owner;
    }

    public void use() {
        owner.removeItem(this);
    }

    
}
