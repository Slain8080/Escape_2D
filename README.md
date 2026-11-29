# ESCAPE 2D

*By Grey Carpendale and Finley Kitchen*

ESCAPE 2D is a Grade 12 computer science final project, written in Java and rendered with the Swing GUI library. It features randomizedmaps that are guaranteed to have at least one path to the exit, enemies that chase you, and items to keep you alive. The goal is to reach the room exit, and get to the next room where your character is preserved. 

<img width="926" height="568" alt="Randomly generated map" src="https://github.com/user-attachments/assets/6fa0ded7-bdd2-4ce3-ad0c-5dfcc40b6573" />

### Running the Game:
To run the game, clone the repository and run App.java in an IDE that can compile Java, such as BlueJ, Visual Studio Code (with appropriate extensions), or IntelliJ. The project can run on Java 8 or later. 


### Map Generation
The map was both our biggest struggle, and the central feature of the design. The main challenge was ensuring that the map was unique but not impossible. To ensure uniqueness, we use a pseudorandom map seed. First, based on the seed, we generate a number of points on the grid. 

Now that we have some points, we want to turn them into lines, and those lines into a path to generate the map around. Firstly, we sort the points by y-coordinate in an array. Then, we start filling in the tiles. We use nested for loops to iterate over each pair of points in our sorted array, generating that "slice/row" of the map based on each tile's proximity to the line passing through the pair of points, treating the array as a cartesian plane and using vectors find the perpendicular distance of the triangle a tile makes with the line. 

This avoids re-mapping tiles and ensures the whole map is filled every time. What is it filled with you may ask? Enemies, empty floors, items, and walls. Edges are always walls and the path is always floor, ensuring the room is completable, but the rest has some element of randomness to make rooms unique. 

### Why is everything a MapTile?
As discussed above, generating the map was tricky. Our solution felt pretty good, but we hadn't planned far beyond it. Helpfully, it allowed us to move the tiles without too much difficulty. Since the game is pretty simple, we decided that the player and enemies would just be a map tile, and movement would move them through the requisite tiles, leaving behind an empty one (trying to move through a wall is the same as not moving). 

Since enemies path towards you, this system allows you to manipulate them into eating other enemies. It also means you must be careful about predicting where they will go to still grab items. You can also get them stuck on walls, so you can dispatch most types carefully without taking damage with good pathing. 

### Escape?
Although there is no way to truly *win*, reaching the bright yellow tile (the exit) is the goal. When you do, you are prompted to proceed (or quit the game), taking you to the next map. This map is generated in the same way with a new seed, but you keep your health, shield, and items. This means you eventually run out of luck and die, but allows a good strategy to have a more lasting impact than it would if you were reset every clear. 

<img width="926" height="568" alt="Exiting the room" src="https://github.com/user-attachments/assets/d565ac9b-7b3f-4a71-854b-c1521e730b21" />
<img width="926" height="568" alt="Shield item" src="https://github.com/user-attachments/assets/c38833e1-f13c-4849-a565-9b11e678b7ca" />
<img width="926" height="568" alt="Death screen" src="https://github.com/user-attachments/assets/8038df91-30dd-4f6d-942a-342d217847e5" />

**Contributions: **
Grey Carpendale: Designed and implemented the map-generation algorithm, tile-based architecture, graphics, enemy behavior, item system, movement mechanics, and gameplay systems.
Finley Kitchen: Suggested the tile-based entity architecture. 

We hope you will enjoy playing! 
