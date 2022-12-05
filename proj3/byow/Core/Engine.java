package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Engine {
    TERenderer ter = new TERenderer();
    /* Feel free to change the width and height. */
    public static final int WIDTH = 80;
    public static final int HEIGHT = 30;

    /**
     * Method used for exploring a fresh world. This method should handle all inputs,
     * including inputs from the main menu.
     */
    public void interactWithKeyboard() {
    }

    /**
     * Method used for autograding and testing your code. The input string will be a series
     * of characters (for example, "n123sswwdasdassadwas", "n123sss:q", "lwww". The engine should
     * behave exactly as if the user typed these characters into the engine using
     * interactWithKeyboard.
     *
     * Recall that strings ending in ":q" should cause the game to quite save. For example,
     * if we do interactWithInputString("n123sss:q"), we expect the game to run the first
     * 7 commands (n123sss) and then quit and save. If we then do
     * interactWithInputString("l"), we should be back in the exact same state.
     *
     * In other words, running both of these:
     *   - interactWithInputString("n123sss:q")
     *   - interactWithInputString("lww")
     *
     * should yield the exact same world state as:
     *   - interactWithInputString("n123sssww")
     *
     * @param input the input string to feed to your program
     * @return the 2D TETile[][] representing the state of the world
     */
    public TETile[][] interactWithInputString(String input) {
        // TODO: Fill out this method so that it run the engine using the input
        // passed in as an argument, and return a 2D tile representation of the
        // world that would have been drawn if the same inputs had been given
        // to interactWithKeyboard().
        //
        // See proj3.byow.InputDemo for a demo of how you can make a nice clean interface
        // that works for many different input types.

        TETile[][] finalWorldFrame = null;
        return finalWorldFrame;
    }
    public class Room {

        public List<byow.Core.Room> rooms = new ArrayList<>();

        public class Position {
            int x;
            int y;


            Position(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        int xp;
        int yp;
        int width;
        int height;

        public static Random random = new Random();

        public Room(int x, int y, int width, int height) {
            xp = x;
            yp = y;
            this.width = width;
            this.height = height;
        }

        public void fillWithNothing(TETile[][] tiles) {
            int height = tiles[0].length;
            int width = tiles.length;
            for (int x = 0; x < width; x += 1) {
                for (int y = 0; y < height; y += 1) {
                    tiles[x][y] = byow.TileEngine.Tileset.NOTHING;
                }
            }
        }

        public static byow.Core.Room createRoom(TETile[][] tiles, TETile tile) {
            //establish random dimensions of room
            int width = RandomUtils.uniform(random, 10) + 1;
            int height = RandomUtils.uniform(random, 10) + 1;
            //forces room to be on screen
            int rec = RandomUtils.uniform(random, 0, height / 2 + 1) * 2;
            //establish random position of room
            int xp = RandomUtils.uniform(random, 0, (Engine.WIDTH - width) / 2) + 1;
            int yp = RandomUtils.uniform(random, 0, (Engine.HEIGHT - height) / 2) + 1;
            if (RandomUtils.bernoulli(random)) {
                width += rec;
            } else {
                height += rec;
            }
            WorldGenerator.Position p = new WorldGenerator.Position(xp, yp);
            for (int i = p.x; i < p.x + height; i++) {
                tiles[i][p.y] = tile;
                for (int j = p.y; j < p.y + width; j++) {
                    tiles[i][j] = tile;
                }
            }
            return new byow.Core.Room(xp, yp, width, height);
        }

        public boolean checkOverlap( byow.Core.Room r) {
//        for (int i = this.xp; i < this.xp + this.width; i++) {
//            for (int j = this.yp; i < this.yp + this.height; j++) {
//                if (tiles[i][j] != Tileset.NOTHING) {
//                    return false;
//                }
//            }
//        }
//        return true;
            return (this.xp + this.width >= r.xp && r.xp + r.width >= this.xp &&
                    this.yp + this.height >= r.yp && r.yp + r.height >= this.yp);
        }

        //same as createRoom just does not draw tiles on screen
        public byow.Core.Room drawRoom(TETile[][] tiles, TETile tile){
            int width = RandomUtils.uniform(random, 10) + 1;
            int height = RandomUtils.uniform(random, 10) + 1;
            int rec = RandomUtils.uniform(random, 0, height / 2 + 1) * 2;
            int xp = RandomUtils.uniform(random, 0, (Engine.WIDTH - width) / 2) + 1;
            int yp = RandomUtils.uniform(random, 0, (Engine.HEIGHT - height) / 2) + 1;
            if (RandomUtils.bernoulli(random)) {
                width += rec;
            } else {
                height += rec;
            }
            return new byow.Core.Room(xp, yp, width, height);
        }
//    private void createRooms(TETile[][] tiles, TETile tile){
//        Room room = new Room(xp, yp, width, height);
//        for (int i = 0; i < 10; i++){
//            Room r = drawRoom(tiles, tile);
//            if (r.checkOverlap(room){
//                continue;
//            }
//        }
//    }
    }









}
