package com.project.asprela.model.entities;

public abstract class Entity {
    protected int x;
    protected int y;
    protected final EntityColor color;
    protected final char symbol;

    public Entity(int x, int y,  char symbol, EntityColor color) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
        this.color = color;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public char getSymbol() { return symbol; }
    public EntityColor getColor() { return color; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract InteractionResult interact(Hero hero);
}
