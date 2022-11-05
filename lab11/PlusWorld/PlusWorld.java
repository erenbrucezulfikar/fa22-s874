package PlusWorld;
import org.junit.Test;
import static org.junit.Assert.*;

import byowTools.TileEngine.TERenderer;
import byowTools.TileEngine.TETile;
import byowTools.TileEngine.Tileset;

import java.util.Random;

/**
 * Draws a world consisting of plus shaped regions.
 */
public class PlusWorld {
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;

    private static final long SEED = 2873123;
    private static final Random RANDOM = new Random(SEED);

    /**
     * Fills the given 2D array of tiles with RANDOM tiles.
     * @param tiles
     */
    public static void fillWithNothing(TETile[][] tiles) {
        int height = tiles[0].length;
        int width = tiles.length;
        for (int x = 0; x < width; x += 1) {
            for (int y = 0; y < height; y += 1) {
                tiles[x][y] = Tileset.NOTHING;
            }
        }
    }

    private static class Position{
        int x;
        int y;

        Position(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static void drawRow(TETile[][] tiles, Position p, TETile tile, int length){
            for (int i = 0; i < length; i ++){
                tiles[p.x + i][p.y] = tile;
            }
    }


    public static void drawPlus(TETile[][] tiles, Position p, int size){

            if (p.x == 0 || p.y == 0){
                return;
            }
            for (int i = 0; i < size; i++){
                drawRow(tiles, p, Tileset.FLOWER, size);
                p = new Position(p.x, p.y+1);
            }
            p = new Position(p.x-size, p.y);
            for (int i = 0; i < size; i++){
                drawRow(tiles, p, Tileset.FLOWER, size * 3);
                p = new Position(p.x, p.y+1);
            }
            p = new Position(p.x+size, p.y);
            for (int i = 0; i < size; i++){
                drawRow(tiles, p, Tileset.FLOWER, size);
                p = new Position(p.x, p.y+1);
            }


    }


    public static void draw(TETile[][] tiles){
        fillWithNothing(tiles);
        Position p = new Position(10, 10);
        drawRow(tiles, p, Tileset.FLOWER, 10);
    }


    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        TETile[][] randomTiles = new TETile[WIDTH][HEIGHT];
        fillWithNothing(randomTiles);

        Position p = new Position(10, 10);
        drawPlus(randomTiles, p, 1);
        //draw(randomTiles);
        //fillWithNothing(randomTiles);

        ter.renderFrame(randomTiles);
    }
}
