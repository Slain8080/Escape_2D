package Escape2D;

import Escape2D.*;
import java.io.*;
import java.util.*;
public class Save
{
    private static String saveFile="saveFile";
    public Save(App world)
    {
        try
        {
            PrintWriter save=new PrintWriter("saveFile.txt");
            save.println(world.getSeed());
            save.close();
        }
        catch(Exception e)
        {

        }
    }
    public static void actionSave(int c)
    {
        try {
            FileReader file=new FileReader("saveFile.txt");
            Scanner sc=new Scanner(file);
            PrintWriter save=new PrintWriter("saveFile.txt");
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
            FileReader file=new FileReader("saveFile.txt");
            Scanner sc=new Scanner(file);
            long s=sc.nextLong();
            world.setSeed(s);
            while(sc.hasNext())
            {
                
            }
        } catch (Exception e) {
            
        }
    }
}
