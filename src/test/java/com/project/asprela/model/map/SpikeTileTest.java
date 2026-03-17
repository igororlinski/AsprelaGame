package com.project.asprela.model.map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpikeTileTest {

    @Test
    void spikeTogglesOverTime() {
        SpikeTile spike = new SpikeTile();
        boolean initial = spike.isActive();

        spike.update(System.currentTimeMillis() + 1000);

        assertNotEquals(initial, spike.isActive(),
                "Spike should toggle active state after enough time passes");
    }

    @Test
    void spikeJustActivated() {
        SpikeTile spike = new SpikeTile();

        boolean initial = spike.isActive();

        spike.update(System.currentTimeMillis() + 1000);

        if (!initial && spike.isActive()) {
            assertTrue(spike.justActivated(),
                    "Spike should report justActivated when transitioning from inactive to active");
        } else {
            assertFalse(spike.justActivated(),
                    "Spike should not report justActivated unless it transitioned to active");
        }
    }

    @Test
    void spikeTypeMatchesActiveState() {
        SpikeTile spike = new SpikeTile();

        if (spike.isActive()) {
            assertEquals(TileType.SPIKE, spike.getType());
        } else {
            assertEquals(TileType.FLOOR, spike.getType());
        }
    }

    @Test
    void spikePassabilityDependsOnState() {
        SpikeTile spike = new SpikeTile();

        if (spike.isActive()) {
            assertFalse(spike.isPassable(), "Active spike should not be passable");
        } else {
            assertTrue(spike.isPassable(), "Inactive spike should be passable");
        }
    }
}
