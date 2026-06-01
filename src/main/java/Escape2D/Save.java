package src.main.java.escape2d;

import java.io.*;
import java.util.*;
public class Save
{
    private static String saveFile = "Esc2DSaveFile.txt";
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
                
            }

            sc.close();
        } catch (Exception e) {
            
        }
    }
}
