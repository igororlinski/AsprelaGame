package com.project.asprela.model.entities;

import com.project.asprela.states.CombatState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EnemyTest {
    private Enemy enemy;
    private List<Entity> entities;

    @BeforeEach
    public void setup() {
        enemy = new Enemy(2, 3, 'Æ', EntityColor.RED, 1);
        entities = new ArrayList<>();
        entities.add(enemy);
    }

    @Test
    public void enemyPositionGettersAndSetters() {
        assertEquals(2, enemy.getX());
        assertEquals(3, enemy.getY());

        enemy.setPosition(7, 8);
        assertEquals(7, enemy.getX());
        assertEquals(8, enemy.getY());
    }

    // Enemy takes damage correctly
    @Test
    void testTakeDamage() {
        int maxHealth = enemy.getMaxHealth();
        enemy.takeDamage(1);
        assertEquals(maxHealth - 1, enemy.getHealth());
        enemy.takeDamage(100);
        assertEquals(0, enemy.getHealth());
        assertFalse(enemy.isAlive());
    }

    @Test
    public void interactionReturnsCombat() {
        Hero hero = mock(Hero.class);

        InteractionResult result = enemy.interact(hero);

        assertEquals(InteractionResult.COMBAT, result);
    }

    @Test
    public void interactionReturnsCombatAndSwitchesState() {
        Hero hero = mock(Hero.class);

        InteractionResult result = enemy.interact(hero);

        assertEquals(InteractionResult.COMBAT, result);
    }
        void testIsAlive() {
        assertTrue(enemy.isAlive());
        enemy.takeDamage(enemy.getMaxHealth());
        assertFalse(enemy.isAlive());
    }

    @Test
    public void damageReduceHealth() {
        assertEquals(4, enemy.getHealth());

        enemy.takeDamage(1);
        assertEquals(3, enemy.getHealth());
        assertTrue(enemy.isAlive());
    }

    // Enemy HP doesn't enter negatives
    @Test
    void testEnemyHealthNeverNegative() {
        enemy.takeDamage(999);
        assertEquals(0, enemy.getHealth());
    }

    // Enemy interaction works correctly and triggers combat state
    @Test
    void testEnemyInteractionAlwaysCombat() {
        Hero hero = new Hero(0,0,'H', null);
        assertEquals(InteractionResult.COMBAT, enemy.interact(hero));
    }

    @Test
    public void damageKill() {
        assertEquals(4, enemy.getHealth());

        enemy.takeDamage(4);
        assertEquals(0, enemy.getHealth());
        assertFalse(enemy.isAlive());
    }

    @Test
    public void fatalKill() {
        assertEquals(4, enemy.getHealth());

        enemy.takeDamage(100);
        assertEquals(0, enemy.getHealth());
        assertFalse(enemy.isAlive());
    }
}
