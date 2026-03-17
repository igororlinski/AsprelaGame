package com.project.asprela.model.map;

public class SpikeTile implements Tile {
    private static final long POP_UP_INTERVAL = 800;

    private boolean active = true;
    private boolean wasActive = false;
    private long nextToggleTime;

    public SpikeTile() {
        this.nextToggleTime = System.currentTimeMillis() + POP_UP_INTERVAL;
        this.wasActive = active;
    }

    public void update(long now) {
        wasActive = active;

        if (now >= nextToggleTime) {
            active = !active;
            nextToggleTime = now + POP_UP_INTERVAL;
        }
    }

    public boolean justActivated() {
        return !wasActive && active;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public boolean isPassable() { return !active; }

    @Override
    public TileType getType() { return active ? TileType.SPIKE : TileType.FLOOR; }
}
