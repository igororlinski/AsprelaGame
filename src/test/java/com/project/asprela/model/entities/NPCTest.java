package com.project.asprela.model.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class NPCTest {
    private NPC npc;
    private Dialogue mockDialogue;

    @BeforeEach
    public void setup() {
        mockDialogue = mock(Dialogue.class);
        npc = new NPC(5, 6, 'P', EntityColor.BLACK_BRIGHT, "Villager", mockDialogue);
    }

    @Test
    public void npcAttributes() {
        assertEquals("Villager", npc.getName());
        assertEquals('P', npc.getSymbol());
        assertEquals(EntityColor.BLACK_BRIGHT, npc.getColor());
    }

    @Test
    public void npcPositionGettersAndSetters(){
        assertEquals(5, npc.getX());
        assertEquals(6, npc.getY());

        npc.setPosition(7, 8);
        assertEquals(7, npc.getX());
        assertEquals(8, npc.getY());
    }

    @Test
    public void getDialogueReturnsDialogue(){
        assertEquals(mockDialogue, npc.getDialogue());
    }

    @Test
    public void interactionReturnsDialogue(){
        Hero hero = mock(Hero.class);

        InteractionResult result = npc.interact(hero);

        assertEquals(InteractionResult.DIALOGUE, result);
    }

}