package com.project.asprela.model.entities;

public class Item extends Entity {
    private final String name;

    public Item(int x, int y, char symbol, String name, EntityColor color) {
        super(x, y, symbol, color);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public InteractionResult interact(Hero hero) {
        return InteractionResult.PICKED_UP;
    }
}
