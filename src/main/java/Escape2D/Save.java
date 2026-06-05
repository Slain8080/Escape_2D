package escape2d;

import java.io.*;
import java.util.*;
/*Save is reponsible for managing the savefile textfile that allpws us to reconstruct the map as it was when the program was last
closed on the device. */
public class Save
{
    private App app;
    protected static String saveFile = "Esc2DSaveFile.txt";

    public Save(App app) { // constructor takes app so it can use it to reference all the other classes belonging to app
        this.app = app;
        try {
            PrintWriter save = new PrintWriter(saveFile);
            save.println(app.getSeed());
            save.close();
        }
        catch(Exception e) { }
    }


    public static void actionSave(char c) { // saves an action to the text file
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

    public void loadSave(App world) { // reads the save file
        try {
            FileReader file=new FileReader(saveFile);
            Scanner sc=new Scanner(file);
            sc.nextLong();
            while(sc.hasNext()) {
                app.actionTurn(sc.next().charAt(0), true);
            }
            sc.close();
            
        } catch (Exception e) {
            
        }
    }
}
