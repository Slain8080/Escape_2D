package escape2d;

//https://en.wikipedia.org/wiki/Static_import#:~:text=Static%20import%20is%20a%20feature,the%20field%20has%20been%20defined, 
//https://docs.oracle.com/javase/8/docs/technotes/guides/language/static-import.html
import static escape2d.Constants.DrawingConstants.*; 

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;

public class App extends JPanel implements KeyListener {

    private final JFrame frame;
    private Save svf;
    private long seed;
    private PlayerTile player;
    private Map map;
    private boolean playing;
    private boolean drawItem = false;

    private final ArrayList<EnemyTile> enemies; // list of enemies that will have enemies added and removed often
    private final ArrayList<EnemyTile> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private final ArrayList<EnemyTile> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { // initialize everything, and set up JTextArea, JPanel (this) and JFrame 

        // TODO check saves first 

        System.out.println("App Made");

        enemies = new ArrayList<>(); // init enemy list 
        enemiesToAdd = new ArrayList<>(); 
        enemiesToDelete = new ArrayList<>(); 
        try 
        {
            FileReader file=new FileReader(Save.saveFile);
            Scanner sc=new Scanner(file);
            if(sc.hasNextLong())
            {
                seed=sc.nextLong();
            }else{
                seed = System.nanoTime();
            }
            sc.close();
        } catch (Exception e) {
            
        }
        // https://stackoverflow.com/questions/12458383/java-random-numbers-using-a-seed 
         // gets a very random number for initializing the seed uniquely every time
        map = new Map(this, seed); // needs to be after enemies so it can spawn them, and before player so it can spawn (needs starting tile)

        player = new PlayerTile(map, map.startTile.x, map.startTile.y); // init player 
        map.tileGrid[map.startTile.y][map.startTile.x] = player; // place player on start tile of the map

        resolveEnemySpawnAndDeath();

        setBorder(BorderFactory.createLineBorder(Color.CYAN)); // https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html
        setBackground(Color.BLUE);
        setLayout(null); // TODO fix so buttons appear
        setFocusable(true);

        addKeyListener(this);
        
        JTextArea guide = new JTextArea(instructions);
        guide.setSize(windowWidth - borderThickness * 2, instructionsBoxHeight);
        guide.setLineWrap(true);
        guide.setEditable(false);
        guide.setBackground(Color.LIGHT_GRAY);
        guide.setBounds(
            2 * borderThickness, 
            totalHeight - instructionsBoxHeight - 2 * borderThickness, 
            windowWidth - borderThickness * 2, 
            instructionsBoxHeight - 2 * borderThickness
        );
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 25);
        guide.setFont(font);
        
        add(guide); 
        setSize(totalWidth, totalHeight);

        frame = new JFrame("Escape2D");
        frame.setSize(totalWidth, totalHeight + 1);
        frame.add(this);
        // frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
        try 
        {
            FileReader file=new FileReader(Save.saveFile);
            Scanner sc=new Scanner(file);
            if(sc.hasNextLong())
            {
                svf.loadSave(this);
            }else{
                
            }
            sc.close();
        } catch (Exception e) {
            
        }
        playing = true;
    }

    public static void main(String[] args) {
        new App();
    }

    @Override
    public void paintComponent(Graphics g) { 
        super.paintComponent(g);

        // Draw Borders, UI, Etc
        g.setColor(Color.CYAN);
        g.drawRect(0, 0, totalWidth - 15, totalHeight - 37);
        g.drawRect(1, 1, totalWidth - 16, totalHeight - 16);
        g.drawRect(borderThickness, borderThickness, windowWidth, windowHeight);
        g.drawRect(borderThickness - 1, borderThickness - 1, windowWidth + 2, windowHeight + 2);
        g.drawRect(borderThickness * 2, windowHeight + borderThickness * 3, windowWidth - borderThickness * 2, instructionsBoxHeight - borderThickness * 2);
        
        // Draw Map -- Includes Enemies, Player, Items, Tiles
        for (MapTile[] tileRow : map.tileGrid) {
            for (MapTile tile : tileRow) {
                tile.draw(g); 
            }
        }

        if (drawItem) {
            MapTile.drawTile(g, player.x, player.y, Color.CYAN);
        }
    }

    public void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
        for (EnemyTile e : enemiesToDelete) {
            enemies.remove(e);
        }
        for (EnemyTile e : enemiesToAdd) {
            enemies.add(e);
        }
    }

    public void resetLevel() { // resets the level/map when you beat the previous one
        enemies.clear();
        enemiesToAdd.clear();
        enemiesToDelete.clear();

        seed = System.currentTimeMillis(); 
        map = new Map(this, seed);
        player.x = map.startTile.x;
        player.y = map.startTile.y;

        repaint();

        // TODO Write new seed to save, and all items on char from last level
    }

    public void resetGame() { // for when you die, resets the player too not just the map
        resetLevel();
        player = new PlayerTile(map, map.startTile.x, map.startTile.y);
        repaint();
    }

    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_A : {
                actionTurn('A', false);
                break;
            } case KeyEvent.VK_D : {
                actionTurn('D', false);
                break;
            } case KeyEvent.VK_W : {
                actionTurn('W', false);
                break;
            } case KeyEvent.VK_S : {
                actionTurn('S', false);
                break;
            } case KeyEvent.VK_J : { 
                actionTurn('J', false);
                break;
            } case KeyEvent.VK_K : {
                actionTurn('K', false);
                break;
            } case KeyEvent.VK_L : {
                actionTurn('L', false);
                break;
            }
        }
    }

    public void actionTurn(char c, boolean fromSave) {
        if (!playing) {
            return;
        }

        boolean success = true;
        switch (c) {
            // case 'A' : {
            //     success = player.move('A');
            //     break;
            // } case 'D' : {
            //     success = player.move('D');
            //     break;
            // } case 'W' : {
            //     success = player.move('W');
            //     break;
            // } case 'S' : {
            //     success = player.move('S');
            //     break;
            // } 
            case 'J' : { 
                if (player.items.isEmpty())
                    success = false;
                else { 
                    player.items.get(0).use();
                }
                break;
            } case 'K' : {
                if (player.items.size() <= 2)
                    success = false;
                else {
                    player.items.get(1).use();
                }
                break;
            } case 'L' : {
                if (player.items.size() <= 3)
                    success = false;
                else {
                    player.items.get(2).use();
                }
                break;
            } default : {
                success = player.move(c);
            }
        }

        if(success && !fromSave) {
            Save.actionSave(c);
        }

        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before they move

        if (success) {
            for (EnemyTile enemy : new ArrayList<>(enemies)) { // this way it stops giving errors
                if (enemies.contains(enemy))
                    enemy.takeTurn();
            }
        }

        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before we move again

        repaint();
    }

    public void keyReleased(KeyEvent e) {

    }

    public void keyTyped(KeyEvent e) {

    }

    public long getSeed() {
        return seed;
    }

    public void setSeed(long s) {
        this.seed=s;
    }

    public PlayerTile getPlayer()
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

    public Map getMap()
    {
        return map;
    }

    public void useItem() {
        drawItem = true;
    }

    public void addPanel(JPanel panel) {
        frame.add(panel);
        frame.setComponentZOrder(panel, 0); // https://stackoverflow.com/questions/3360898/jpanel-component-draw-order
        frame.revalidate();
        frame.repaint();
    }
    public void removePanel(JPanel panel) {
        frame.remove(panel);
        frame.setComponentZOrder(panel, 0);
        frame.revalidate();
        frame.repaint();
    }

    public void setPlaying(boolean bool) {
        playing = bool;
    }
}