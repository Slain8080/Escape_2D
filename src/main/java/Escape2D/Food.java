package Escape2D;

public class Food extends Item
{
    public Food(Entity owner)
    {
        super(owner);
    }
    @Override
    public void use()
    {
        owner.hitPoints +=1;
        super.use();
    }
}
