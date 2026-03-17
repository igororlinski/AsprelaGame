package com.project.asprela.model.entities;

import com.project.asprela.model.map.Map;

import java.util.ArrayList;
import java.util.List;

public class Exploration {
    private final Map map;
    private final Hero hero;
    private final List<Entity> entities;

    public Exploration(Map map, Hero hero, List<Entity> entities) {
        this.map = map;
        this.hero = hero;
        this.entities = entities;
    }

    public Map getMap() {
        return map;
    }

    public Hero getHero() {
        return hero;
    }

    public List<Entity> getEntities() {
        return entities;
    }

    public List<Entity> getAdjacentInteractables() {
        List<Entity> result = new ArrayList<>();

        for (Entity e : entities) {
            if (e == hero) continue;
            if (isAdjacent(hero, e)) {
                result.add(e);
            }
        }
        return result;
    }

    private boolean isAdjacent(Entity a, Entity b) {
        int dx = Math.abs(a.getX() - b.getX());
        int dy = Math.abs(a.getY() - b.getY());
        return dx + dy == 1;
    }
}
