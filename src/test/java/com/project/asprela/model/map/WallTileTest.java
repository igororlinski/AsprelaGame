package com.project.asprela.model.map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WallTileTest {
    @Test
    void WallNotPassable() {
        WallTile tile = new WallTile();
        assertFalse(tile.isPassable());
    }

    @Test
    void getTypeReturnsWall() {
        WallTile tile = new WallTile();
        assertEquals(TileType.WALL, tile.getType());
    }
}
