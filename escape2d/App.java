 
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;

public class App extends JPanel implements KeyListener {

    private final JFrame frame;

    private long seed;
    private PlayerTile player;
    private Map map;

    private final ArrayList<EnemyTile> enemies; // list of enemies that will have enemies added and removed often
    private final ArrayList<EnemyTile> enemiesToAdd; // list of enemies to add (for avoiding issues by editing main list in several files at once) 
    private final ArrayList<EnemyTile> enemiesToDelete; // list of enemies to remove (also for avoiding such issues) 

    public App() { // initialize everything, and set up JTextArea, JPanel (this) and JFrame 

        // TODO check saves first 

        enemies = new ArrayList<>(); // init enemy list 
        enemiesToAdd = new ArrayList<>(); 
        enemiesToDelete = new ArrayList<>(); 

        // https://stackoverflow.com/questions/12458383/java-random-numbers-using-a-seed 
        seed = System.nanoTime(); // gets a very random number for initializing the seed uniquely every time
        map = new Map(this, seed); // needs to be after enemies so it can spawn them, and before player so it can spawn (needs starting tile)

        player = new PlayerTile(map, map.startTile.x, map.startTile.y); // init player 
        map.tileGrid[map.startTile.y][map.startTile.x] = player; // place player on start tile of the map

        resolveEnemySpawnAndDeath();

        setBorder(BorderFactory.createLineBorder(Color.CYAN)); // https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html
        setBackground(Color.BLUE);
        setLayout(null);
        setFocusable(true);

        addKeyListener(this);
        
        JTextArea guide = new JTextArea(DrawingConstants.instructions);
        guide.setSize(DrawingConstants.windowWidth - DrawingConstants.borderThickness * 2, DrawingConstants.instructionsBoxHeight);
        guide.setLineWrap(true);
        guide.setEditable(false);
        guide.setBackground(Color.LIGHT_GRAY);
        guide.setBounds(
            2 * DrawingConstants.borderThickness, 
            DrawingConstants.totalHeight - DrawingConstants.instructionsBoxHeight - 2 * DrawingConstants.borderThickness, 
            DrawingConstants.windowWidth - DrawingConstants.borderThickness * 2, 
            DrawingConstants.instructionsBoxHeight - 2 * DrawingConstants.borderThickness
        );
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 25);
        guide.setFont(font);
        
        add(guide); 
        setSize(DrawingConstants.totalWidth, DrawingConstants.totalHeight);

        frame = new JFrame("Escape2D");
        frame.setSize(DrawingConstants.totalWidth, DrawingConstants.totalHeight + 1);
        frame.add(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }

    @Override
    public void paintComponent(Graphics g) { 
        super.paintComponent(g);

        // Draw Borders, UI, Etc
        g.setColor(Color.CYAN);
        g.drawRect(0, 0, DrawingConstants.totalWidth - 15, DrawingConstants.totalHeight - 37);
        g.drawRect(1, 1, DrawingConstants.totalWidth - 16, DrawingConstants.totalHeight - 16);
        g.drawRect(DrawingConstants.borderThickness, DrawingConstants.borderThickness, DrawingConstants.windowWidth, DrawingConstants.windowHeight);
        g.drawRect(DrawingConstants.borderThickness - 1, DrawingConstants.borderThickness - 1, DrawingConstants.windowWidth + 2, DrawingConstants.windowHeight + 2);
        g.drawRect(DrawingConstants.borderThickness * 2, DrawingConstants.windowHeight + DrawingConstants.borderThickness * 3, DrawingConstants.windowWidth - DrawingConstants.borderThickness * 2, DrawingConstants.instructionsBoxHeight - DrawingConstants.borderThickness * 2);
        
        // Draw Map -- Includes Enemies, Player, Items, Tiles
        for (MapTile[] tileRow : map.tileGrid) {
            for (MapTile tile : tileRow) {
                tile.draw(g); 
            }
        }
    }

    private void resolveEnemySpawnAndDeath() { // only called once at the start of each tick, so no adding things from several files at once
        for (EnemyTile e : enemiesToDelete) {
            enemies.remove(e);
        }
        for (EnemyTile e : enemiesToAdd) {
            enemies.add(e);
        }
    }

    private void resetLevel() { // resets the level/map when you beat the previous one
        enemies.clear();
        enemiesToAdd.clear();
        enemiesToDelete.clear();

        seed = System.currentTimeMillis(); 
        map = new Map(this, seed);
        player.x = map.startTile.x;
        player.y = map.startTile.y;

        // TODO Write new seed to save, and all items on char from last level
    }

    public void resetGame() { // for when you die, deletes the player too not just the map
        resetLevel();
        player = new PlayerTile(map, map.startTile.x, map.startTile.y);
    }

    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn

        boolean success = true;
        switch (code) {
            case KeyEvent.VK_A : {
                success = player.move('L');
                Save.actionSave(code);
                break;
            } case KeyEvent.VK_D : {
                success = player.move('R');
                Save.actionSave(code);
                break;
            } case KeyEvent.VK_W : {
                success = player.move('U');
                Save.actionSave(code);
                break;
            } case KeyEvent.VK_S : {
                success = player.move('D');
                Save.actionSave(code);
                break;
            } case KeyEvent.VK_J : { 
                if (player.items.isEmpty())
                    success = false;
                else { 
                    player.items.get(0).use();
                    Save.actionSave(code);
                }
                break;
            } case KeyEvent.VK_K : {
                if (player.items.size() <= 2)
                    success = false;
                else {
                    player.items.get(1).use();
                    Save.actionSave(code); 
                }
                break;
            } case KeyEvent.VK_L : {
                if (player.items.size() <= 3)
                    success = false;
                else {
                    player.items.get(2).use();
                    Save.actionSave(code);
                }
                break;
            }
        }

        if (player.getDistance(map.endTile.x, map.endTile.y) <= 1) {
            resetLevel();
        }

        if (success) {
            for(EnemyTile enemy : enemies) {
                enemy.takeTurn();
            }
        }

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
}
