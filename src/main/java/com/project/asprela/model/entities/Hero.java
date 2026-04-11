package com.project.asprela.model.entities;

import com.project.asprela.designpatternutility.HeroListener;
import com.project.asprela.model.combat.DamageDice;
import com.project.asprela.view.exploration.effects_and_fragments.HPState;
import com.project.asprela.model.entities.InventoryChange;

import java.util.ArrayList;
import java.util.List;

public class Hero extends Entity {
    private final List<HeroListener> listeners = new ArrayList<>();
    private final List<Item> inventory = new ArrayList<>();
    private final int maxHealth;
    private int health;
    private DamageDice damageDice;
    private final HPState hpState = new HPState();

    public Hero(int x, int y, char symbol, EntityColor color) {
        super(x, y, symbol, color);
        this.maxHealth = 5;
        this.health = maxHealth;
        this.damageDice = DamageDice.D2;
    }

    public void takeDamage(int dmg, HealthChangeCause cause) {
        health = Math.max(0, health - dmg);
        notifyHealthChanged(cause);
        if (health <= 0) notifyDeath();
    }

    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
        notifyHealthChanged(HealthChangeCause.HEAL);
    }

    private void notifyHealthChanged(HealthChangeCause cause) {
        for (HeroListener listener : listeners) {
            listener.onHealthChanged(health, maxHealth, cause);
        }
    }

    private void notifyDeath() {
        for (HeroListener listener : listeners) {
            listener.onHeroDeath();
        }
    }

    public void addToInventory(Item item) {
        inventory.add(item);
        notifyInventoryChanged(item, InventoryChange.ADDED);
    }

    public void removeFromInventory(Item item) {
        inventory.remove(item);
        notifyInventoryChanged(item, InventoryChange.REMOVED);
    }

    private void notifyInventoryChanged(Item item, InventoryChange change) {
        for (HeroListener listener : listeners) {
            listener.onItemChange(item, change);
        }
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int rollAttack() {
        return damageDice.roll();
    }

    public void upgradeDice() {
        this.damageDice = damageDice.upgrade();
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void addListener(HeroListener listener) {
        listeners.add(listener);
    }

    public void removeListener(HeroListener listener) {
        listeners.remove(listener);
    }

    public HPState getHpState() {
        return hpState;
    }

    public InteractionResult interact(Hero hero) {
        return InteractionResult.NONE;
    };
}
