package src.main.java.escape2d;

public class FoodTile extends ItemTile {
    public FoodTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void use() {
        super.use();
        world.app.getPlayer().hitPoints += 1;
    }
}
