package byow.Core;
import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Room {

    public List<Room> rooms = new ArrayList<>();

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

    public static Room createRoom(TETile[][] tiles, TETile tile) {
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
        return new Room(xp, yp, width, height);
    }

    public boolean checkOverlap( Room r) {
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
    public Room drawRoom(TETile[][] tiles, TETile tile){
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
        return new Room(xp, yp, width, height);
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





























