package Escape2D;

import java.awt.event.*;
import java.util.ArrayList;

import Escape2D.EnemyTile;

public class App implements ActionListener, KeyListener
{

    private long seed;
    private Player player;
    private Map map;

    private ArrayList<EnemyTile> enemies; // list of enemies that will have enemies added and removed often
    private ArrayList<EnemyTile> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private ArrayList<EnemyTile> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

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

        for(EnemyTile enemy : enemies) {
            enemy.takeTurn();
        }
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

    }
    public void keyTyped(KeyEvent e)
    {

    }
    public Player getPlayer()
    {
        return player;
    }
    public void removeEnemy(EnemyTile enemy) { // schedule removing enemies for next tick
        enemiesToDelete.add(enemy);
    }
    public void addEnemy(EnemyTile enemy) { // schedule adding enemies for next tick
        enemiesToAdd.add(enemy);
    }
    private void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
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