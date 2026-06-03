package escape2d;

import java.io.*;
import java.util.*;
import java.awt.event.*;
public class Save
{
    private App app;
    protected static String saveFile = "Esc2DSaveFile.txt";
    public Save(App app) {
        this.app = app;
        try
        {
            PrintWriter save = new PrintWriter(saveFile);
            save.println(app.getSeed());
            save.close();
        }
        catch(Exception e) { }
    }


    public static void actionSave(char c)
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
            sc.nextLong();
            while(sc.hasNext())
            {
                app.actionTurn(sc.next().charAt(0), true);
            }
            sc.close();
            
        } catch (Exception e) {
            
        }
    }
}
