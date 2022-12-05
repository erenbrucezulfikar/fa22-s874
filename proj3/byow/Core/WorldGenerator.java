package byow.Core;
import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

import java.util.List;
import java.util.Random;

public class WorldGenerator {

    public static int WIDTH = 80;

    public static int HEIGHT = 30;
    private static long SEED = 3284;

    private static Random RANDOM = new Random(SEED);

    private static Random ran = new Random();

    private static List<Room> rooms;
    ;

    public static void fillWithNothing(TETile[][] tiles) {
        int height = tiles[0].length;
        int width = tiles.length;
        for (int x = 0; x < width; x += 1) {
            for (int y = 0; y < height; y += 1) {
                tiles[x][y] = byow.TileEngine.Tileset.NOTHING;
            }
        }
    }

    public static class Position {
        int x;
        int y;

        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public class Room {
        int xp;
        int yp;
        int width;
        int height;

        public Room(int x, int y, int width, int height) {
            xp = x;
            yp = y;
            this.width = width;
            this.height = height;
        }

        public boolean checkOverlap(Room r) {
            return (this.xp + this.width >= r.xp && r.xp + r.width >= this.xp &&
                    this.yp + this.height >= r.yp && r.yp + r.height >= this.yp);
        }
    }

    public static boolean isValidPos(Position p) {
        return (!(p.x < 0 || p.x >= WIDTH || p.y < 0 || p.y >= HEIGHT));
    }

    public static void drawRoom(TETile[][] tiles, TETile tile) {
        int length = RandomUtils.uniform(ran, 10) + 1;
        int width = RandomUtils.uniform(ran, 10) + 1;
        int rec = RandomUtils.uniform(ran, 0, length / 2 + 1) * 2;
        int x = RandomUtils.uniform(ran, 0, (WIDTH - width) / 2) + 1;
        int y = RandomUtils.uniform(ran, 0, (HEIGHT - length) / 2) + 1;
        if (RandomUtils.bernoulli(ran)) {
            width += rec;
        } else {
            length += rec;
        }
        Position p = new WorldGenerator.Position(x, y);
        for (int i = p.x; i < p.x + length; i++) {
//            Position p = new WorldGenerator.Position(x + i, y);
//            if (isValidPos(p)) {
            tiles[i][p.y] = tile;
//            }
            for (int j = p.y; j < p.y + width; j++) {
                tiles[i][j] = tile;
            }

        }
    }

    //return new Room(x, y, width, length);
    // }

//    public List<Room> createRooms() {
//        TERenderer ter = new TERenderer();
//        ter.initialize(Engine.WIDTH, Engine.HEIGHT);
//
//        TETile[][] randomTiles = new TETile[Engine.WIDTH][Engine.HEIGHT];
//        WorldGenerator.fillWithNothing(randomTiles);
//        for (int i = 0; i < 100; i++) {
//            Room r = drawRoom(randomTiles, Tileset.FLOOR);
//            boolean isOverlap = false;
//            for (Room room : rooms) {
//                if (r.checkOverlap(room)) {
//                    isOverlap = true;
//                    break;
//                }
//            }
//            rooms.add(r);
//
//        }
//        return null;
//    }
}














//    public void main(String[] args) {
//        TERenderer ter = new TERenderer();
//        ter.initialize(WIDTH, HEIGHT);
//
//        TETile[][] randomTiles = new TETile[WIDTH][HEIGHT];
//        fillWithNothing(randomTiles);
//
//        Position p = new Position(10, 10);
//        drawRoom(randomTiles, Tileset.FLOWER);
//
//
//        ter.renderFrame(randomTiles);
//    }


//}
