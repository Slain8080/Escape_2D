package Escape2D;

import javax.swing.JTextArea;

@SuppressWarnings("naming")
public class Constants {
    // PLAYER Constants
    public class PlayerConstants { 
        public final static int baseHealth = 5;
        public final static int baseDamage = 0;
        public final static int baseSpeed = 1;
    }

    // ENEMY Constants
    public class EnemyConstants {
        public final static int fastDamage = 1;
        public final static int rangeDamage = 1;

        public final static int fastMove = 1;
        public final static int rangeMove = 1;
    }

    // DRAWING CONSTANTS
    public class DrawingConstants {

        public final static String instructions = "Get to the Yellow Tile to Escape\n" +
                                                  "Use WASD to Move\n" + 
                                                  "Use JKL to use Items\n" +
                                                  "Press Any Other Button to Skip Turn\n" + 
                                                  "GLHF!\n";

        public final static int instructionsBoxHeight = 250, // space for UI under the game screen
                                borderThickness = 15, // goes around window, and around game screen
                                tileSize = 30, // tiles are squares of this size side length (in pixels)
                                windowWidth = 900, // 30 tiles wide
                                windowHeight = 540, // 18 tiles high (total tiles = 540) 
                                totalHeight = windowHeight + borderThickness * 5 + instructionsBoxHeight,
                                totalWidth = windowWidth + borderThickness * 2;
    }


}
