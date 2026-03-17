package com.project.asprela.model.map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;

public class MapTest {

    private Map map;
    private final int WIDTH = 10;
    private final int HEIGHT = 10;

    @BeforeEach
    public void setup() {
        map = new Map(WIDTH, HEIGHT);
    }

    @Test
    public void mapInitializationTest()
    {
        assertEquals(WIDTH, map.getWidth());
        assertEquals(HEIGHT, map.getHeight());
    }

    @Test
    public void mapInitializesWithFloors() {
        assertInstanceOf(FloorTile.class, map.getTile(0, 0));
        assertInstanceOf(FloorTile.class, map.getTile(WIDTH - 1, HEIGHT - 1));
        assertInstanceOf(FloorTile.class, map.getTile(5, 5));
    }

    @Test
    public void getTileReturnsWallWhenOutOfBounds() {
        assertInstanceOf(WallTile.class, map.getTile(-1, 0));
        assertInstanceOf(WallTile.class, map.getTile(0, -1));

        assertInstanceOf(WallTile.class, map.getTile(WIDTH, 0));
        assertInstanceOf(WallTile.class, map.getTile(0, HEIGHT));
    }

    @Test
    public void setTileUpdatesTheMap() {
        Tile mockTile = Mockito.mock(Tile.class);

        map.setTile(1, 1, mockTile);

        assertSame(mockTile, map.getTile(1, 1));
    }

    @Test
    public void setTileIgnoresOutOfBounds() {
        Tile mockTile = Mockito.mock(Tile.class);

        map.setTile(-5, -5, mockTile);

        assertInstanceOf(WallTile.class, map.getTile(-5, -5));
    }

    @Test
    public void isInBounds() {
        assertTrue(map.isInBounds(0, 0));
        assertTrue(map.isInBounds(WIDTH - 1, HEIGHT - 1));

        assertFalse(map.isInBounds(-1, 0));
        assertFalse(map.isInBounds(WIDTH, 0));
    }

    @Test
    public void isPassableFloor() {
        assertFalse(map.isPassable(0, 0));
    }

    @Test
    public void isPassableWall() {
        assertTrue(map.isPassable(-1, -1));
    }

    @Test
    public void updateCallsUpdateOnSpikeTiles() {
        SpikeTile mockSpike = Mockito.mock(SpikeTile.class);

        map.setTile(2, 2, mockSpike);

        long time = 1000;
        map.update(time);

        Mockito.verify(mockSpike, times(1)).update(time);
    }
}
