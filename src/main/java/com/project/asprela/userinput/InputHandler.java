package com.project.asprela.userinput;

import com.project.asprela.model.map.Map;
import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

import java.util.List;

public class InputHandler {

    private final Map map;
    private final Hero hero;
    private final List<Entity> entities;

    private GUI.ACTION lastAction;

    public InputHandler(Map map, Hero hero, List<Entity> entities) {
        this.map = map;
        this.hero = hero;
        this.entities = entities;
    }

    public Command handleAction(GUI.ACTION action) {
        this.lastAction = action;

        return switch (action) {
            case UP -> new MoveCommand(hero, map, entities, 0, -1);
            case DOWN -> new MoveCommand(hero, map, entities, 0, 1);
            case LEFT -> new MoveCommand(hero, map, entities, -1, 0);
            case RIGHT -> new MoveCommand(hero, map, entities, 1, 0);
            default -> null;
        };
    }

    public boolean shouldExit() {
        return lastAction == GUI.ACTION.QUIT;
    }

    public boolean shouldInteract() {
        return lastAction == GUI.ACTION.INTERACT;
    }

    public boolean shouldOpenInventory() {
        return lastAction == GUI.ACTION.INVENTORY;
    }
}
