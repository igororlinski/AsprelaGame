package com.project.asprela.model.entities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ItemTest {
    @Test
    public void itemPositionGettersAndSetters(){
        Item item = new Item(1, 2, 'Ś',"Star", EntityColor.BLACK_BRIGHT);
        assertEquals("Star", item.getName());
        assertEquals('Ś', item.getSymbol());
        assertEquals(1, item.getX());
        assertEquals(2, item.getY());

        item.setPosition(7, 8);
        assertEquals(7, item.getX());
        assertEquals(8, item.getY());
    }

    @Test
    public void interactionReturnsPickedUp(){
        Item item = new Item(1, 2, 'Ś',"Star", EntityColor.BLACK_BRIGHT);
        Hero hero = mock(Hero.class);

        InteractionResult result = item.interact(hero);

        assertEquals(InteractionResult.PICKED_UP, result);
    }
}
