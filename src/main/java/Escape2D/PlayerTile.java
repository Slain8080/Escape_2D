package escape2d;

import java.util.ArrayList;
import escape2d.Constants.PlayerConstants;
import java.awt.*;

public class PlayerTile extends EntityTile {

    protected ArrayList<ItemTile> items;

    public PlayerTile(Map map, int x, int y) {
        super(map, x, y);

        items = new ArrayList<>();

        this.hitPoints = PlayerConstants.baseHealth;
        this.damage = PlayerConstants.baseDamage;
        this.moveSpeed = PlayerConstants.baseSpeed; // never increases rn

        // isValid = false; // seems to do nothing

        world.app.setPlaying(true);
    }

    public void removeItem(ItemTile item) {
        items.remove(item);
    }
    public void addItem(ItemTile item) {
        items.add(item);
    }


    @Override
    public void draw(Graphics g) {
        drawTile(g, x, y, Color.BLUE);
    }
    
    public double getDistance(EnemyTile enemy)
    {
        int dx = enemy.getX()-this.x;
        int dy = enemy.getY()-this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public double getDistance(int x,int y)
    {
        int dx = x - this.x;
        int dy = y - this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    @Override
    public void die() {
        world.app.setPlaying(false);
        world.app.resetGame();
    }
}
