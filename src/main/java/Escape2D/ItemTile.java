package escape2d;

import java.awt.*;

public abstract class ItemTile extends MapTile { // TODO make items/enemies check if they can reach the end tile with the recursive maze solve from class

    public ItemTile(Map map, int x, int y) {
        super(map, x, y);

        world.app.addItem(this);
    }

    @Override
    public void take() {
        if(world.app.getPlayer().getDistance(this.getX(),this.getY())==0)
        {
            world.app.getPlayer().addItem(this);
            world.app.removeItem(this);
        }
    }

    @Override
    public void use() {
        world.app.getPlayer().removeItem(this);
        world.app.useItem();
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.GREEN);
    }
    
}
