package com.project.asprela.model.map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FloorTileTest {
    @Test
    void floorIsAlwaysPassable() {
        FloorTile tile = new FloorTile();
        assertTrue(tile.isPassable());
    }

    @Test
    void getTypeReturnsFloor() {
        FloorTile tile = new FloorTile();
        assertEquals(TileType.FLOOR, tile.getType());
    }
}
