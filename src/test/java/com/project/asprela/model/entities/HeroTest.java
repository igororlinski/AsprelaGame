package com.project.asprela.model.entities;

import com.project.asprela.designpatternutility.HeroListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HeroTest {
    private Hero hero;
    private HeroListener mockListener;

    @BeforeEach
    public void setup() {
        hero = new Hero(2, 3, '╫', EntityColor.GREEN);
        mockListener = Mockito.mock(HeroListener.class);
        hero.addListener(mockListener);
    }

    @Test
    public void heroHasCorrectSymbol() {
        assertEquals('╫', hero.getSymbol());
    }

    @Test
    public void heroHasCorrectColor() {
        assertEquals(EntityColor.GREEN, hero.getColor());
    }

    // health and damage logic
    @Test
    public void damageReducesHealth() {
        hero.takeDamage(2, HealthChangeCause.DAMAGE_ENEMY);

        assertEquals(3, hero.getHealth());
        assertTrue(hero.isAlive());
    }

    @Test
    public void healthNotDropBelowZero() {
        hero.takeDamage(100, HealthChangeCause.DAMAGE_ENEMY);

        assertEquals(0, hero.getHealth());
        assertFalse(hero.isAlive());
    }

    @Test
    public void healIncreasesHealth() {
        hero.takeDamage(4, HealthChangeCause.DAMAGE_ENEMY); // 1 HP left

        hero.heal(2);

        assertEquals(3, hero.getHealth());
    }

    @Test
    public void healingNotExceedMaxHealth() { // max is 5 hp
        hero.takeDamage(1, HealthChangeCause.DAMAGE_ENEMY); // 4 HP

        hero.heal(50); // Try to over-heal

        assertEquals(5, hero.getHealth());
        assertEquals(hero.getMaxHealth(), hero.getHealth());
    }

    @Test
    void testHeal() {
        hero.takeDamage(3, HealthChangeCause.DAMAGE_ENEMY);
        hero.heal(2);
        assertEquals(hero.getMaxHealth() - 1, hero.getHealth());
        hero.heal(10);
        assertEquals(hero.getMaxHealth(), hero.getHealth());
    }

    // Player takes damage correctly
    @Test
    void testTakeDamage() {
        hero.takeDamage(2, HealthChangeCause.DAMAGE_ENEMY);
        assertEquals(hero.getMaxHealth() - 2, hero.getHealth());
        verify(mockListener).onHealthChanged(hero.getHealth(), hero.getMaxHealth(), HealthChangeCause.DAMAGE_ENEMY);
    }

    // Player dies correctly (listener notices)
    @Test
    void testTakeDamageAndDeath() {
        hero.takeDamage(100, HealthChangeCause.DAMAGE_ENEMY);
        assertEquals(0, hero.getHealth());
        verify(mockListener).onHeroDeath();
    }


    // listener notifications

    @Test
    public void notifiedOnHealthChange() {
        hero.takeDamage(1, HealthChangeCause.DAMAGE_TRAP);

        verify(mockListener, times(1)).onHealthChanged(4, 5, HealthChangeCause.DAMAGE_TRAP);
    }

    @Test
    public void notifiedOnHealing() {
        hero.takeDamage(2, HealthChangeCause.DAMAGE_TRAP);
        reset(mockListener); // Clear previous interaction from takeDamage

        hero.heal(1);

        verify(mockListener, times(1)).onHealthChanged(4, 5, HealthChangeCause.HEAL);
    }

    @Test
    public void notifiedOnDeath() {
        hero.takeDamage(10, HealthChangeCause.DAMAGE_TRAP);

        verify(mockListener, times(1)).onHeroDeath();
    }

    @Test
    public void removedListenersAreNotNotified() {
        hero.removeListener(mockListener);

        hero.takeDamage(1, HealthChangeCause.DAMAGE_TRAP);

        // Verify no interactions occurred
        verifyNoInteractions(mockListener);
    }


    // combat

    @Test
    public void rollAttackReturnValue(){
        int damage = hero.rollAttack();
        assertTrue(damage >= 1 && damage <=2); // hero has D2 dice
    }

    // Rolling dice is in a correct range
    @Test
    void testRollAttackRange() {
        for (int i = 0; i < 100; i++) {
            int attack = hero.rollAttack();
            assertTrue(attack >= 1 && attack <= 2);
        }
        hero.upgradeDice();
        for (int i = 0; i < 100; i++) {
            int attack = hero.rollAttack();
            assertTrue(attack >= 1 && attack <= 3);
        }
    }

    // inventory

    @Test
    public void inventoryStoresItems() {
        Item item = new Item(1, 1, 'Ś', "Gem",  EntityColor.GREEN);
        int size = hero.getInventory().size();

        hero.addToInventory(item);

        assertEquals(size + 1, hero.getInventory().size());
        assertSame(item, hero.getInventory().getLast());
    }


    @Test
    public void inventoryCanStoreMultipleItems() {
        int size = hero.getInventory().size();

        Item a = new Item(1, 1, 'A', "It", EntityColor.BLUE);
        Item b = new Item(2, 2, 'B', "It", EntityColor.BLUE);
        Item c = new Item(3, 3, 'C', "It", EntityColor.BLUE);

        hero.addToInventory(a);
        hero.addToInventory(b);
        hero.addToInventory(c);

        assertEquals(size + 3, hero.getInventory().size());
        assertTrue(hero.getInventory().contains(a));
        assertTrue(hero.getInventory().contains(b));
        assertTrue(hero.getInventory().contains(c));
    }

    @Test
    public void inventoryReferenceIsStable() {
        var original = hero.getInventory();
        hero.addToInventory(new Item(1, 1, 'S',"X", EntityColor.BLUE));

        assertSame(original, hero.getInventory());
    }

    @Test
    public void addingNullItemIsAllowedButStoredAsNull() {
        int size = hero.getInventory().size();
        hero.addToInventory(null);

        assertEquals(size + 1, hero.getInventory().size());
        assertNull(hero.getInventory().getLast());
    }
}
