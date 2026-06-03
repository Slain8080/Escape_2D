package escape2d;

import java.io.*;
import java.util.*;
import java.awt.event.*;
public class Save
{
    protected static String saveFile = "Esc2DSaveFile.txt";
    public Save(App world)
    {
        try
        {
            PrintWriter save = new PrintWriter(saveFile);
            save.println(world.getSeed());
            save.close();
        }
        catch(Exception e) { }
    }


    public static void actionSave(int c)
    {
        try {
            FileReader file=new FileReader(saveFile);
            Scanner sc=new Scanner(file);
            PrintWriter save=new PrintWriter(saveFile);
            while(sc.hasNext())
            {
                save.println(sc.nextLine());
            }
            sc.close();
            save.println(c);
            save.close();
        } catch (Exception e) {
            
        }
    }
    public void loadSave(App world)
    {
        try 
        {
            FileReader file=new FileReader(saveFile);
            Scanner sc=new Scanner(file);
            long s=sc.nextLong();
            while(sc.hasNext())
            {
                boolean success = true;
            switch (Integer.parseInt(sc.next())) {
                case KeyEvent.VK_A : {
                    success = world.getPlayer().move('L');
                    Save.actionSave(Integer.parseInt(sc.next()));
                    break;
                } case KeyEvent.VK_D : {
                    success = world.getPlayer().move('R');
                    Save.actionSave(Integer.parseInt(sc.next()));
                    break;
                } case KeyEvent.VK_W : {
                    success = world.getPlayer().move('U');
                    Save.actionSave(Integer.parseInt(sc.next()));
                    break;
                } case KeyEvent.VK_S : {
                    success = world.getPlayer().move('D');
                    Save.actionSave(Integer.parseInt(sc.next()));
                    break;
                } case KeyEvent.VK_J : { 
                    if (world.getPlayer().items.isEmpty())
                        success = false;
                    else { 
                        world.getPlayer().items.get(0).use();
                        Save.actionSave(Integer.parseInt(sc.next()));
                    }
                    break;
                } case KeyEvent.VK_K : {
                    if (world.getPlayer().items.size() <= 2)
                        success = false;
                    else {
                        world.getPlayer().items.get(1).use();
                        Save.actionSave(Integer.parseInt(sc.next())); 
                    }
                    break;
                } case KeyEvent.VK_L : {
                    if (world.getPlayer().items.size() <= 3)
                        success = false;
                    else {
                        world.getPlayer().items.get(2).use();
                        Save.actionSave(Integer.parseInt(sc.next()));
                    }
                    break;
                }
            }
            world.resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn
                world.repaint(); // refresh graphics before turn

                if (world.getPlayer().x == world.getMap().endTile.x && world.getPlayer().y == world.getMap().endTile.y) {
                    world.resetLevel();
                }

                for(EnemyTile enemy : world.getEnemies()) {
                    enemy.takeTurn();
                }
            sc.close();
            }
        } catch (Exception e) {
            
        }
    }
}
