package com.project.asprela.controller.exploration;

import com.project.asprela.model.map.FloorTile;
import com.project.asprela.model.map.Map;
import com.project.asprela.model.map.SpikeTile;
import com.project.asprela.model.map.WallTile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MapLoader {
    public static Map load() throws IOException {
        InputStream is = MapLoader.class.getResourceAsStream("/Map/Map.txt");
        if (is == null) throw new IOException("Map file not found: ");

        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        String line;
        int height = 0;
        int width = 0;

        while ((line = br.readLine()) != null) {
            width = Math.max(width, line.length());
            height++;
        }
        br.close();

        Map map = new Map(width, height);

        is = MapLoader.class.getResourceAsStream("/Map/Map.txt");
        br = new BufferedReader(new InputStreamReader(is));
        int y = 0;
        while ((line = br.readLine()) != null) {
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                map.setTile(x, y, switch (c) {
                    case '#' -> new WallTile();
                    case '^' -> new SpikeTile();
                    default -> new FloorTile();
                });
            }
            y++;
        }
        br.close();

        return map;
    }
}
