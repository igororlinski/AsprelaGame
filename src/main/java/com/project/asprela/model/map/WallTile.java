package com.project.asprela.model.map;

public class WallTile implements Tile {
    @Override
    public boolean isPassable() { return false; }

    @Override
    public TileType getType() { return TileType.WALL; }
}
