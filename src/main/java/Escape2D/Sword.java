package Escape2D;

public class Sword extends Item
{
    public Sword(Entity owner)
    {
        super(owner);
        owner.damage +=1;
    }
}
