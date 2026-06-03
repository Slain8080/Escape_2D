package escape2d;

public class JavelinTile extends ItemTile
{
    public JavelinTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void use() {
        super.use();
        for(EnemyTile e:world.app.getEnemies())
        {
            if(world.app.getPlayer().getDistance(e)<=2)
            {
                world.app.removeEnemy(e);
                return;
            }
        }
    }
}
