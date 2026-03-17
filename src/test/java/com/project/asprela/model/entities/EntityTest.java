package com.project.asprela.model.entities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EntityTest {

    @Test
    public void heroPositionGettersAndSetters() {
        Hero hero = new Hero(3, 4, '╫', EntityColor.GREEN);
        assertEquals(3, hero.getX());
        assertEquals(4, hero.getY());

        hero.setPosition(7, 8);
        assertEquals(7, hero.getX());
        assertEquals(8, hero.getY());
    }

    @Test
    public void heroHasCorrectSymbol() {
        Hero hero = new Hero(0,0, '╫', EntityColor.GREEN);
        assertEquals('╫', hero.getSymbol());
    }

    @Test
    public void heroHasCorrectColor() {
        Hero hero = new Hero(0,0, '╫', EntityColor.GREEN);
        assertEquals(EntityColor.GREEN, hero.getColor());
    }
}
