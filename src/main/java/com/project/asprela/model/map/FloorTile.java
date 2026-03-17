package com.project.asprela.model.map;

public class FloorTile implements Tile {
    @Override
    public boolean isPassable() { return true; }

    @Override
    public TileType getType() { return TileType.FLOOR; }
}
