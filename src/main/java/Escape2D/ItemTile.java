package escape2d;

import java.awt.*;

// Items are a class that could be extended by many types of item, ex shields, 
// heals, other buffs, etc. They are collected and then used
public abstract class ItemTile extends MapTile { 

    public ItemTile(Map map, int x, int y) {
        super(map, x, y);
    }

    @Override
    public void take() { // gives the item to the player that stepped on the tile
        world.app.getPlayer().addItem(this);
    }

    @Override
    public void use() { // the item is removed from the pllayer and that it draws in the next frame
        world.app.getPlayer().removeItem(this);
        world.app.useItem();
    }

    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.GREEN); // overrides drawing to change its colour
    }
    
}
