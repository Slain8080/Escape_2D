package Escape2D;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import Escape2D.Enemies.Enemy;

public class App implements ActionListener{

    private long seed;
    private Player player;
    private Map map;

    private ArrayList<Enemy> enemies; // list of enemies that will have enemies added and removed often
    private ArrayList<Enemy> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private ArrayList<Enemy> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { 
        enemies = new ArrayList<>(); // init enemy list 
        player = new Player(this); // init player

        seed = System.currentTimeMillis(); 
        map = new Map(this, seed);
    }

    @Override
    public void actionPerformed(ActionEvent e) { // resolves one turn
        resolveEnemySpawnAndDeath();

        player.takeTurn(); 

        for(Enemy enemy : enemies) {
            enemy.takeTurn();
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