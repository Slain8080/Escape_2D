package Escape2D;

public abstract class Item { // TODO make items/enemies check if they can reach the end tile with the recursive maze solve from class

    Entity owner;

    public Item(Entity owner) {
        this.owner = owner;
    }

    public void use() {
        owner.removeItem(this);
    }

    
}
