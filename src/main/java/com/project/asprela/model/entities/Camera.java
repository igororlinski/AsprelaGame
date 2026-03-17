package com.project.asprela.model.entities;

public class Camera {

    private int camX;
    private int camY;
    private int viewportW;
    private int viewportH;

    public Camera(int viewportW, int viewportH) {
        this.viewportW = viewportW;
        this.viewportH = viewportH;
    }

    public void centerOn(int worldX, int worldY, int worldW, int worldH) {
        camX = worldX - viewportW / 2;
        camY = worldY - viewportH / 2;

        camX = Math.max(0, Math.min(camX, worldW - viewportW));
        camY = Math.max(0, Math.min(camY, worldH - viewportH));
    }

    public int toScreenX(int worldX) {
        return worldX - camX;
    }

    public int toScreenY(int worldY) {
        return worldY - camY;
    }

    public boolean isVisible(int worldX, int worldY) {
        int x = toScreenX(worldX);
        int y = toScreenY(worldY);
        return x >= 0 && y >= 0 && x < viewportW && y < viewportH;
    }

    public int getCamX() { return camX; }
    public int getCamY() { return camY; }
}

