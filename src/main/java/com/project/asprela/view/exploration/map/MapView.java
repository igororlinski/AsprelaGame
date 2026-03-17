package com.project.asprela.view.exploration.map;

import com.project.asprela.model.entities.Camera;
import com.project.asprela.ui.GUI;
import com.project.asprela.model.map.Map;
import com.project.asprela.model.map.TileType;

public class MapView {

    public void draw(Map map, GUI gui, Camera camera) {
        int screenW = gui.getWidth();
        int screenH = gui.getHeight();

        for (int y = 0; y < screenH; y++) {
            for (int x = 0; x < screenW; x++) {

                int mx = camera.getCamX() + x;
                int my = camera.getCamY() + y;

                if (!map.isInBounds(mx, my)) {
                    gui.drawWall(x, y);
                    continue;
                }

                TileType type = map.getTile(mx, my).getType();

                switch (type) {
                    case WALL -> gui.drawWall(x, y);
                    case FLOOR -> gui.drawFloor(x, y);
                    case SPIKE -> gui.drawSpike(x, y);
                }
            }
        }
    }
}

