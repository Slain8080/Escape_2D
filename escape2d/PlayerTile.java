
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.*;


// this is the player class, it acts as a tile in many ways, but also has more functions as 
// it is of course actually controlled and has more features than the automatous enemies
public class PlayerTile extends EntityTile {

    protected ArrayList<ItemTile> items; // has a list of items for pick up.use

    public int shield;

    public PlayerTile(Map map, int x, int y) {
        super(map, x, y);

        items = new ArrayList<>();

        this.hitPoints = Constants.baseHealth;
        this.damage = Constants.baseDamage;
        this.moveSpeed = Constants.baseSpeed; // never increases rn
        this.shield = 0;
        isValid = false;

        world.app.setPlaying(true);
    }
    public PlayerTile(Map map, int x, int y, int hp, int shield, ArrayList<ItemTile> items) {
        super(map, x, y);

        this.items = items;
        this.hitPoints = hp;
        this.damage = Constants.baseDamage;
        this.moveSpeed = Constants.baseSpeed; // never increases rn
        this.shield = shield;
        isValid = false;

        world.app.setPlaying(true);
    }

    public void removeItem(ItemTile item) { // removes an item from the list (for when it is used)
        items.remove(item);
    }
    public void addItem(ItemTile item) { // adds an item to the list (for when it is picked up)
        items.add(item);
    }


    @Override
    public void draw(Graphics g) { // draws the tile
        drawTile(g, x, y, Color.BLUE); // draws in a unique colour
    }
    
    public double getDistance(EnemyTile enemy) // useful for finding if an enemy can attack the player
    {
        int dx = enemy.getX()-this.x;
        int dy = enemy.getY()-this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public double getDistance(int x,int y) // overloaded so it could be used elsewhere too
    {
        int dx = x - this.x;
        int dy = y - this.y;

        return Math.sqrt((dx * dx) + (dy * dy));
    }

    public void damage(int dmg, boolean piercing) { // allows killing the player
        if (!piercing && shield > 0) {
            shield -= dmg;
            if (shield <= 0) shield = 0;
        } 
        else {
            this.hitPoints -= dmg;
            if(hitPoints <= 0) {
                die();
            }
        }
    }

    @Override
    public void die() { // creates a panel that asks you if you want to continue playing, yes restarts, no exits. 
        world.app.setPlaying(false);

        JPanel myPanel = new JPanel();
        JLabel restart = new JLabel("Restart?");
        restart.setFont(new Font(Font.MONOSPACED, 0, 25));
        myPanel.add(restart);

        System.out.println("Died and paused");
        int result = JOptionPane.showConfirmDialog(null, myPanel, 
                "Womp Womp, You Died", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            world.app.resetGame();
            world.app.setPlaying(true);
        } else {
            System.exit(0);  // https://stackoverflow.com/questions/22452930/terminating-a-java-program
        }

        // this stuff is from unit 1 when we learned JOptionPanes
    }
    
    public int getHitPoints() {
        return hitPoints;
    }
}
