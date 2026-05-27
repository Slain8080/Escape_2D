package Escape2D;

public class FoodTile extends ItemTile
{
    public FoodTile(Player owner)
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
