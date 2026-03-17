package com.project.asprela.controller.exploration;

import com.project.asprela.model.map.Map;
import com.project.asprela.model.map.TileType;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class MapLoaderTest {

    @Test
    void mapLoadsSuccessfully() throws IOException {
        Map map = MapLoader.load();

        assertNotNull(map, "Loaded map should not be null");
        assertTrue(map.getWidth() > 0, "Map width should be greater than 0");
        assertTrue(map.getHeight() > 0, "Map height should be greater than 0");
    }

    @Test
    void mapContainsAtLeastOneWallTile() throws IOException {
        Map map = MapLoader.load();

        boolean foundWall = false;

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                if (map.getTile(x, y).getType() == TileType.WALL) {
                    foundWall = true;
                    break;
                }
            }
        }

        assertTrue(foundWall, "Map should contain at least one WALL tile");
    }
}
