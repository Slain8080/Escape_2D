package Escape2D;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import static Escape2D.Constants.DrawingConstants.*;

public class App extends JPanel implements ActionListener, KeyListener {

    private final JFrame frame;

    private long seed;
    private Player player;
    private Map map;

    private final ArrayList<EnemyTile> enemies; // list of enemies that will have enemies added and removed often
    private final ArrayList<EnemyTile> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private final ArrayList<EnemyTile> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { 

        // TODO check saves first 

        enemies = new ArrayList<>(); // init enemy list 
        enemiesToAdd = new ArrayList<>(); // init enemy list 
        enemiesToDelete = new ArrayList<>(); // init enemy list 

        // https://stackoverflow.com/questions/12458383/java-random-numbers-using-a-seed 
        seed = System.nanoTime(); // gets a very random number for initializing the seed uniquely every time
        map = new Map(this, seed); // needs to be after enemies so it can spawn them, and before player so it can spawn (needs starting tile)

        player = new Player(this, map.startTile.x, map.startTile.y); // init player on start tile of the map

        setBorder(BorderFactory.createLineBorder(Color.CYAN)); // https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html

        frame = new JFrame("Escape2D");
        frame.setSize(totalWidth, totalHeight);
        frame.add(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBackground(Color.BLUE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }


    protected void resetLevel() { // resets the level/map when you beat the previous one
        enemies.clear();
        enemiesToAdd.clear();
        enemiesToDelete.clear();

        seed = System.currentTimeMillis(); 
        map = new Map(this, seed);
        player.xPos = map.startTile.x;
        player.yPos = map.startTile.y;

        // TODO Write new seed to save, and all items on char from last level
    }

    public void resetGame() { // for when you die, deletes the player too not just the map
        resetLevel();
        player = new Player(this, map.startTile.x, map.startTile.y);
    }

    @Override
    public void actionPerformed(ActionEvent e) { // resolves one turn
        // resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn
        // repaint(); // refresh graphics before turn

        // player.takeTurn(); // moving, using items

        // if (player.xPos == map.endTile.x && player.yPos == map.endTile.y) {
        //     resetLevel();
        // }

        // for(EnemyTile enemy : enemies) {
        //     enemy.takeTurn();
        // }
    }
    public long getSeed()
    {
        return seed;
    }
    public void setSeed(long s)
    {
        this.seed=s;
    }
    public void keyPressed(KeyEvent e)
    {
        Player p=getPlayer();
        int c=e.getKeyCode();
        if(c==KeyEvent.VK_A)
        {
            p.move(-1,0);
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_D)
        {
            p.move(1,0);
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_W)
        {
            p.move(0,-1);
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_S)
        {
            p.move(0,1);
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_J)
        {
            p.items.get(0).use();
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_K)
        {
            p.items.get(1).use();
            Save.actionSave(c);
        }else if(c==KeyEvent.VK_L)
        {
            p.items.get(2).use();
            Save.actionSave(c);
        }
    }
    public void keyReleased(KeyEvent e)
    {
        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn
        repaint(); // refresh graphics before turn

        if (player.xPos == map.endTile.x && player.yPos == map.endTile.y) {
            resetLevel();
        }

        for(EnemyTile enemy : enemies) {
            enemy.takeTurn();
        }
    }
    public void keyTyped(KeyEvent e)
    {
        
    }

    @Override
    public void paintComponent(Graphics g) { 
        super.paintComponent(g);

        // Draw Borders, UI, Etc
        g.setColor(Color.CYAN);
        g.drawRect(0, 0, totalWidth, totalHeight);
        g.drawRect(0, 0, 50, 50);


        // Draw Map -- Includes Enemies, Player, Items, Tiles
        for (MapTile[] tileRow : map.tileGrid) {
            for (MapTile tile : tileRow) {
                tile.draw(g); // some tiles seem to be null??
            }
        }
    }

    public Player getPlayer()
    {
        return player;
    }
    public ArrayList<EnemyTile> getEnemies()
    {
        return enemies;
    }
    public void removeEnemy(EnemyTile enemy) { // schedule removing enemies for next tick
        enemiesToDelete.add(enemy);
    }
    public void addEnemy(EnemyTile enemy) { // schedule adding enemies for next tick
        enemiesToAdd.add(enemy);
    }
    protected void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
        for (EnemyTile e : enemiesToDelete) {
            enemies.remove(e);
        }
        for (EnemyTile e : enemiesToAdd) {
            enemies.add(e);
        }
    }
    public Map getMap()
    {
        return map;
    }
}