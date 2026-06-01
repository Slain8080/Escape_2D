package escape2d;

import java.io.*;
import java.util.*;
import java.awt.Component;
import java.awt.event.*;
public class Save
{
    private static String saveFile = "Esc2DSaveFile.txt";
    private static ArrayList<Component> g;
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
            world.setSeed(s);
            while(sc.hasNext())
            {
                if(Integer.parseInt(sc.next())==KeyEvent.VK_A)
                {
                    world.getPlayer().move(-1,0);
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_D)
                {
                    world.getPlayer().move(1,0);
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_W)
                {
                    world.getPlayer().move(0,-1);
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_S)
                {
                    world.getPlayer().move(0,1);
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_J)
                {
                    world.getPlayer().items.get(0).use();
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_K)
                {
                    world.getPlayer().items.get(1).use();
                    Save.actionSave(Integer.parseInt(sc.next()));
                }else if(Integer.parseInt(sc.next())==KeyEvent.VK_L)
                {
                    world.getPlayer().items.get(2).use();
                    Save.actionSave(Integer.parseInt(sc.next()));
                }
                world.resolveEnemySpawnAndDeath(); // deal with enemy deaths/spawns before turn
                world.repaint(); // refresh graphics before turn

                if (world.getPlayer().xPos == world.getMap().endTile.x && world.getPlayer().yPos == world.getMap().endTile.y) {
                    world.resetLevel();
                }

                for(EnemyTile enemy : world.getEnemies()) {
                    enemy.takeTurn();
                }
            }

            sc.close();
        } catch (Exception e) {
            
        }
    }
}
