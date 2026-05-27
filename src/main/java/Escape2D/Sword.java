package Escape2D;

public class Sword extends ItemTile
{
    public Sword(Player owner)
    {
        super(owner);
        owner.damage +=1;
    }
}
