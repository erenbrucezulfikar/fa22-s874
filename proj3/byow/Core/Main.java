package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

/** This is the main entry point for the program. This class simply parses
 *  the command line inputs, and lets the byow.Core.Engine class take over
 *  in either keyboard or input string mode.
 */
public class Main {


    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(Engine.WIDTH, Engine.HEIGHT);

        TETile[][] randomTiles = new TETile[Engine.WIDTH][Engine.HEIGHT];
        WorldGenerator.fillWithNothing(randomTiles);

        for (int i = 0; i < 10; i++) {
            Room r = Room.createRoom(randomTiles, Tileset.FLOOR);

        }


        ter.renderFrame(randomTiles);


//        if (args.length > 2) {
//            System.out.println("Can only have two arguments - the flag and input string");
//            System.exit(0);
//        } else if (args.length == 2 && args[0].equals("-s")) {
//            Engine engine = new Engine();
//            engine.interactWithInputString(args[1]);
//            System.out.println(engine.toString());
//        } else {
//            Engine engine = new Engine();
//            engine.interactWithKeyboard();
//        }
//    }
    }
}
