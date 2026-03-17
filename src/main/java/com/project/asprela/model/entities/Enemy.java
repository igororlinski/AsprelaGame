package com.project.asprela.model.entities;

public class Enemy extends Entity {
    private final int level;
    private int health;
    private int maxHealth;

    public Enemy(int x, int y, char symbol, EntityColor color, int level) {
        super(x, y, symbol, color);
        this.level = level;
        this.maxHealth = level+3;
        this.health = maxHealth;
    }

    public int getLevel() {
        return level;
    }

    public void takeDamage(int dmg) {
        health = Math.max(0, health - dmg);
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public InteractionResult interact(Hero hero) {
        return InteractionResult.COMBAT;
    }
}
