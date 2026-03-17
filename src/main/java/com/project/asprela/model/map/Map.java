package com.project.asprela.model.map;

public class Map {

    private final Tile[][] tiles;

    public Map(int width, int height) {
        tiles = new Tile[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = new FloorTile();
            }
        }
    }

    public void update(long now) {
        for (int y = 0; y < getHeight(); y++) {
            for (int x = 0; x < getWidth(); x++) {
                Tile tile = tiles[y][x];
                if (tile instanceof SpikeTile spike) {
                    spike.update(now);
                }
            }
        }
    }

    public Tile getTile(int x, int y) {
        if (x < 0 || x >= getWidth() || y < 0 || y >= getHeight()) {
            return new WallTile();
        }
        return tiles[y][x];
    }

    public void setTile(int x, int y, Tile tile) {
        if (x >= 0 && x < getWidth() && y >= 0 && y < getHeight()) {
            tiles[y][x] = tile;
        }
    }

    public boolean isPassable(int x, int y) {
        return !getTile(x, y).isPassable();
    }

    public int getWidth() {
        return tiles[0].length;
    }

    public int getHeight() {
        return tiles.length;
    }

    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < getWidth()
                && y >= 0 && y < getHeight();
    }
}
