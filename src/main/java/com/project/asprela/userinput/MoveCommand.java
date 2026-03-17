package com.project.asprela.userinput;

import com.project.asprela.model.map.Map;
import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Hero;

import java.util.List;

public class MoveCommand implements Command {

    private final Hero hero;
    private final Map map;
    private final List<Entity> entities;
    private final int dx;
    private final int dy;

    public MoveCommand(Hero hero, Map map, List<Entity> entities, int dx, int dy) {
        this.hero = hero;
        this.map = map;
        this.entities = entities;
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void execute() {
        int newX = hero.getX() + dx;
        int newY = hero.getY() + dy;

        if (map.isPassable(newX, newY)) return;

        for (Entity e : entities) {
            if (e != hero && e.getX() == newX && e.getY() == newY) return;
        }

        hero.setPosition(newX, newY);
    }
}
