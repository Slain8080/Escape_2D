package Escape2D;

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
        public final static int fastHealth = 1,
                                fastDamage = 1;

        public final static int rangeHealth = 1,
                                rangeDamage = 1;

        public final static int fastMove = 1;
        public final static int rangeMove = 1;
    }

    // DRAWING CONSTANTS
    public class DrawingConstants {
        public enum TileType {
            PLAYER,
            EMPTY,
            ITEM,
            WALL,
            FAST,
            RANGED,
            START,
            END,
            PATH
        } // use TileType.values()[i] to get i'th item, use TileType.ordinal() to get i

        public final static int bottomScreenBound = 250, // space for UI under the game screen
                                borderThickness = 15, // goes around window, and around game screen
                                tileSize = 30, // tiles are squares of this size side length (in pixels)
                                windowWidth = 900, // 30 tiles wide
                                windowHeight = 450, // 20 tiles high (total tiles = 600) TODO: 600 may be too many
                                totalHeight = windowHeight + borderThickness * 2 + bottomScreenBound,
                                totalWidth = windowWidth + borderThickness * 2;
    }


}
