package Escape2D;

public abstract class ItemTile { // TODO make items/enemies check if they can reach the end tile with the recursive maze solve from class

    Player owner;

    public ItemTile(Player owner) {
        this.owner = owner;
    }

    public void use() {
        owner.removeItem(this);
    }

    
}
