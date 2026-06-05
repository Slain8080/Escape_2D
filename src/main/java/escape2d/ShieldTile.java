package escape2d;

public class ShieldTile extends ItemTile { // this item gives a bit of shield. it is more effective than health, but could be pierced!
    public ShieldTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void use() {
        super.use();
        world.app.getPlayer().shield += 2;
    }
}
