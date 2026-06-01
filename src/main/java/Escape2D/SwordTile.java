package src.main.java.escape2d;

public class SwordTile extends ItemTile {
    public SwordTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void use() {
        super.use();
        world.app.getPlayer().damage += 1;
    }
}
