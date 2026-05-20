package Escape2D;

import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JPanel; // TODO: This

public class App extends JPanel implements ActionListener{

    private long seed;
    private Player player;
    private Map map;

    private ArrayList<Enemy> enemies; // list of enemies that will have enemies added and removed often
    private ArrayList<Enemy> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private ArrayList<Enemy> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { 
        enemies = new ArrayList<>(); // init enemy list 
        // player = new Player(this); // init player

        seed = System.currentTimeMillis(); 
        map = new Map(this, seed);
    }

    public static void main(String[] args) {
        App app = new App();
        
    }

    @Override
    public void actionPerformed(ActionEvent e) { // resolves one turn
        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn
        repaint(); // refresh graphics before turn

        player.takeTurn(); // moving, using items

        for(Enemy enemy : enemies) { // moving enemies after turn
            enemy.takeTurn();
        }
    }

    @Override
    public void paint(Graphics g) {
        // Draw Map -- Includes Enemies, Player, Items, Tiles
        for (MapTile[] tileRow : map.tileGrid) {
            for (MapTile tile : tileRow) {
                tile.draw(g);
            }
        }
    }

    public Player getPlayer()
    {
        return player;
    }

    public void removeEnemy(Enemy enemy) { // schedule removing enemies for next tick
        enemiesToDelete.add(enemy);
    }
    public void addEnemy(Enemy enemy) { // schedule adding enemies for next tick
        enemiesToAdd.add(enemy);
    }
    private void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
        for (Enemy e : enemiesToDelete) {
            enemies.remove(e);
        }
        for (Enemy e : enemiesToAdd) {
            enemies.add(e);
        }
    }
}