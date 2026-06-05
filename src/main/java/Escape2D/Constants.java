package escape2d;

@SuppressWarnings("naming")
public class Constants { // a class to store all the static game elements like enemy and player starting stats, and frame dimensions
    // PLAYER Constants
    public class PlayerConstants { 
        public final static int baseHealth = 5;
        public final static int baseDamage = 100;
        public final static int baseSpeed = 1;
    }

    // ENEMY Constants
    public class EnemyConstants {
        public final static int fastDamage = 1,
                                piercerDamage = 1,
                                rangeDamage = 1;

        public final static int fastMove = 2, 
                                piercerMove = 1,
                                rangeMove = 1;

        
    }

    // DRAWING CONSTANTS
    public class DrawingConstants {

        public final static String instructions = "\t\tWELCOME TO ESCAPE2D!\n" + 
                                                  "  -  Get to the Yellow Tile to Escape\n" +
                                                  "  -  Turns are MOVING or USING AN ITEM\n" +
                                                  "  -  Use WASD to MOVE\n" + 
                                                  "  -  Use JKL to USE ITEMS \n" + 
                                                  "  -  GLHF!\n";

        public final static int instructionsBoxHeight = 250, // space for UI under the game screen
                                borderThickness = 15, // goes around window, and around game screen
                                tileSize = 30, // tiles are squares of this size side length (in pixels)
                                windowWidth = 900, // 30 tiles wide
                                windowHeight = 540, // 18 tiles high (total tiles = 540) 
                                totalHeight = windowHeight + borderThickness * 5 + instructionsBoxHeight,
                                totalWidth = windowWidth + borderThickness * 3; 
    }


}
