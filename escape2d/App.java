
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;

public class App extends JPanel implements KeyListener { // the main class, ties everything else together to draw, update. etc.

    private final JFrame frame;
    private Save saveSystem;
    private long seed; // the number we initialize our Random with, so that the map is reproducible and can be reconstructed from a saved seed
    private PlayerTile player;
    private Map map;

    private boolean playing = true;
    private boolean drawItem = false; // changes graphics a bit to signify use of item

    private final ArrayList<EnemyTile> enemies; // list of enemies that will have enemies added and removed often
    private final ArrayList<EnemyTile> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private final ArrayList<EnemyTile> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { // initialize everything, and set up JTextArea, JPanel (this) and JFrame 

        enemies = new ArrayList<>(); // init enemy list 
        enemiesToAdd = new ArrayList<>(); 
        enemiesToDelete = new ArrayList<>(); 

        try {
            FileReader file = new FileReader(Save.saveFile);
            Scanner sc = new Scanner(file);
            if(sc.hasNextLong()) {
                seed=sc.nextLong(); // check for a seed, otherwise generate one
            } else {
                seed = System.nanoTime();
                // https://stackoverflow.com/questions/12458383/java-random-numbers-using-a-seed 
                // gets a very random number for initializing the seed uniquely every time
            }
            sc.close();
        } catch (Exception e) { }

        map = new Map(this, seed); 
        player = new PlayerTile(map, map.startTile.x, map.startTile.y); // init player 
        map.tileGrid[map.startTile.y][map.startTile.x] = player; // place player on start tile of the map

        resolveEnemySpawnAndDeath();

        setBorder(BorderFactory.createLineBorder(Color.CYAN)); // https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html
        setBackground(Color.BLUE);
        setLayout(null);
        setFocusable(true);

        addKeyListener(this);
    
        
        JTextArea guide = new JTextArea(Constants.instructions);
        guide.setSize(Constants.windowWidth - Constants.borderThickness * 2, Constants.instructionsBoxHeight);
        guide.setLineWrap(true);
        guide.setEditable(false);
        guide.setBackground(Color.LIGHT_GRAY);
        guide.setBounds(
            2 * Constants.borderThickness, 
            Constants.totalHeight - Constants.instructionsBoxHeight - 2 * Constants.borderThickness, 
            Constants.windowWidth - Constants.borderThickness * 2, 
            Constants.instructionsBoxHeight - 2 * Constants.borderThickness
        );
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 25);
        guide.setFont(font);
        
        add(guide); 
        setSize(Constants.totalWidth, Constants.totalHeight);

        frame = new JFrame("Escape2D");
        frame.setSize(Constants.totalWidth, Constants.totalHeight + 1);
        frame.add(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);

        try {
            FileReader file = new FileReader(Save.saveFile);
            Scanner sc=new Scanner(file);
            if(sc.hasNextLong()) {
                saveSystem.loadSave(this); // try and load the save from the rile if it exists
            } 
            sc.close();
        } catch (Exception e) {
            
        }
        
        setPlaying(true);
        
    }

    public static void main(String[] args) { // initialize the app
        new App();
    }

    @Override
    public void paintComponent(Graphics g) {  // draw everything
        super.paintComponent(g);

        // Draw Borders, UI, Etc
        g.setColor(Color.CYAN);
        g.drawRect(0, 0, Constants.totalWidth - 15, Constants.totalHeight - 37);
        g.drawRect(1, 1, Constants.totalWidth - 16, Constants.totalHeight - 16);
        g.drawRect(Constants.borderThickness, Constants.borderThickness, Constants.windowWidth, Constants.windowHeight);
        g.drawRect(Constants.borderThickness - 1, Constants.borderThickness - 1, Constants.windowWidth + 2, Constants.windowHeight + 2);
        g.drawRect(Constants.borderThickness * 2, Constants.windowHeight + Constants.borderThickness * 3, Constants.windowWidth - Constants.borderThickness * 2, Constants.instructionsBoxHeight - Constants.borderThickness * 2);
        
        // Draw Map -- Includes Enemies, Player, Items, Tiles
        for (MapTile[] tileRow : map.tileGrid) {
            for (MapTile tile : tileRow) {
                tile.draw(g); 
            }
        }

        if (drawItem) {
            MapTile.drawTile(g, player.x, player.y, Color.CYAN);
            drawItem = false;
        }

        // drawing health bar
        g.setColor(Color.RED);
        g.drawRect(Constants.borderThickness, Constants.borderThickness, 5 * Constants.tileSize, Constants.tileSize);
        for (int x = 0; x < player.getHitPoints(); x ++) {
            MapTile.drawTile(g, x, 0, Color.RED);
        }

        for (int x = 0; x < player.shield; x ++) {
            MapTile.drawTile(g, x + 5, 0, Color.CYAN);
        }
    }

    // removes/adds enemies as needed so they die/appear and take turns
    public void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
        for (EnemyTile e : enemiesToDelete) {
            enemies.remove(e);
        }
        for (EnemyTile e : enemiesToAdd) {
            enemies.add(e);
        }

        enemiesToAdd.clear();
        enemiesToDelete.clear();
    }

    public void resetLevel() { // resets the level/map when you beat the previous one
        enemies.clear();
        enemiesToAdd.clear();
        enemiesToDelete.clear();

        seed = System.nanoTime(); 
        map = new Map(this, seed);

        player = new PlayerTile(map, map.startTile.x, map.startTile.y, player.hitPoints, player.shield, new ArrayList(player.items));
        map.tileGrid[player.y][player.x] = player;
        playing = true;

        repaint();
    }

    public void resetGame() { // for when you die, resets the player too not just the map
        resetLevel();
        player = new PlayerTile(map, map.startTile.x, map.startTile.y);
        map.tileGrid[map.startTile.y][map.startTile.x] = player;
        playing = true;
        repaint();
    }

    public void keyPressed(KeyEvent e) { // reads the keys pressed and passes them to the action interpreter
        // we use a second method so that we can more easily store the info for redoing the save in a text file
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

    // performs the actual turn when the palyer clicks an action button
    public void actionTurn(char c, boolean fromSave) {
        if(!playing) // freeze the state when daed and not restarted yet
        {
            System.out.println("dead");
            return;
        } 

        repaint(); // redraw before turn

        boolean success = true; // this var exists to ensure enemies only move if the player presses a valid button
        switch (c) {
            case 'A' : {
                success = player.move('A'); // move returns whether it succeeded in moving to make this line work
                break;
            } case 'D' : {
                success = player.move('D');
                break;
            } case 'W' : {
                success = player.move('W');
                break;
            } case 'S' : {
                success = player.move('S');
                break;
            } case 'J' : { 
                if (player.items.isEmpty())
                    success = false;
                else { 
                    player.items.get(0).use(); // make sure you have the items to use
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
            }
        }

        
        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before they move

        if (success) {
            for (EnemyTile enemy : new ArrayList<>(enemies)) { // using enemies was able to call reset game, wiping enemies, causing a concurrentModificationException
                if (enemies.contains(enemy))
                    enemy.takeTurn();
            }

            if(!fromSave) 
                saveSystem.actionSave(c);
        }

        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before we move again

        repaint();
    }

    public void keyReleased(KeyEvent e) { // mandatory extension of abstract method in KeyListener interface

    }

    public void keyTyped(KeyEvent e) { // same as previous method

    }

    public long getSeed() { // getter method for seed for the savefile
        return seed;
    }

    public void setSeed(long s) { // can set the seed, also for savefile
        this.seed=s;
    }

    public PlayerTile getPlayer() { // gets the player so enemies can interact with it esaily 
        return player;
    }
    public ArrayList<EnemyTile> getEnemies() { // gets the arraylist of enemies
        return enemies;
    }

    public void removeEnemy(EnemyTile enemy) { // schedule removing enemies for next tick
        enemiesToDelete.add(enemy);
    }

    public void addEnemy(EnemyTile enemy) { // schedule adding enemies for next tick
        enemiesToAdd.add(enemy);
    }

    public Map getMap() { // returns the map belonging to the app
        return map;
    }

    public void useItem() { // makes item usage draw
        drawItem = true;
    }

    public void setPlaying (boolean bool) { // allows setting the state of the game (paused or playing)
        playing = bool;
    }
    
    public void win() {
        playing = false; // pasue game
        
        JPanel myPanel = new JPanel();
        JLabel restart = new JLabel("Play Again?");
        restart.setFont(new Font(Font.MONOSPACED, 0, 25));
        myPanel.add(restart);

        int result = JOptionPane.showConfirmDialog(null, myPanel, 
                "Victory! Well Done", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            //resetGame();
            resetLevel();
            playing = true;
        } else {
            System.exit(0); // https://stackoverflow.com/questions/22452930/terminating-a-java-program
        }
    }
}