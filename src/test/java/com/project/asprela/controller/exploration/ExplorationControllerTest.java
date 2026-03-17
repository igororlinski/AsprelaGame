package com.project.asprela.controller.exploration;

import com.project.asprela.model.entities.*;
import com.project.asprela.model.map.Map;
import com.project.asprela.model.map.SpikeTile;
import com.project.asprela.model.map.Tile;
import com.project.asprela.states.GameState;
import com.project.asprela.ui.GUI;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExplorationControllerTest {
    private ExplorationController controller;
    private Exploration model;
    private Map map;
    private Hero hero;
    private GUI gui;

    @BeforeEach
    public void setup() {
        model = Mockito.mock(Exploration.class);
        map = Mockito.mock(Map.class);
        hero = Mockito.mock(Hero.class);
        gui = Mockito.mock(GUI.class);

        Mockito.when(model.getMap()).thenReturn(map);
        Mockito.when(model.getHero()).thenReturn(hero);
        Mockito.when(model.getEntities()).thenReturn(Collections.emptyList());

        // Basic map default: hero is on a generic safe tile
        Mockito.when(map.getTile(Mockito.anyInt(), Mockito.anyInt())).thenReturn(Mockito.mock(Tile.class));

        controller = new ExplorationController(model);
    }

    @Test
    public void requestsExit() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.QUIT);

        controller.update(gui);

        assertTrue(controller.isExitRequested());
    }

    @Test
    public void requestsInventory() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.INVENTORY);

        controller.update(gui);

        assertTrue(controller.shouldOpenInventory());

        // Verify reset works
        controller.resetInventoryRequest();
        assertFalse(controller.shouldOpenInventory());
    }

    @Test
    public void testInteractionTriggers() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.INTERACT);

        // Setup an adjacent NPC
        Entity mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.interact(hero)).thenReturn(InteractionResult.DIALOGUE);

        Mockito.when(model.getAdjacentInteractables()).thenReturn(List.of(mockNPC));

        controller.update(gui);

        // Verify Controller State updated
        assertEquals(InteractionResult.DIALOGUE, controller.shouldInteract());
        assertSame(mockNPC, controller.getInteractedEntity());

        // Verify reset works
        controller.resetInteractionResult();
        assertEquals(InteractionResult.NONE, controller.shouldInteract());
        assertNull(controller.getInteractedEntity());
    }

    @Test
    public void NoInteractionIfNoAdjacent() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.INTERACT);
        // List is empty
        Mockito.when(model.getAdjacentInteractables()).thenReturn(Collections.emptyList());

        controller.update(gui);

        assertEquals(InteractionResult.NONE, controller.shouldInteract());
        assertNull(controller.getInteractedEntity());
    }

    @Test
    public void testMoveCommand() throws IOException {
        // Verify InputHandler creates and executes command
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.RIGHT);

        Mockito.when(hero.getX()).thenReturn(5);
        Mockito.when(hero.getY()).thenReturn(5);

        // Allow movement to (6,5)
        Mockito.when(map.isPassable(6, 5)).thenReturn(false); // false = no collision

        controller.update(gui);

        // Verify Hero moved
        Mockito.verify(hero, Mockito.times(1)).setPosition(6, 5);
    }

    @Test
    public void testSpikeDamage() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.NONE);

        SpikeTile mockSpike = Mockito.mock(SpikeTile.class);

        Mockito.when(hero.getX()).thenReturn(2);
        Mockito.when(hero.getY()).thenReturn(2);
        Mockito.when(map.getTile(2, 2)).thenReturn(mockSpike);

        // spike not activated yet
        Mockito.when(mockSpike.justActivated()).thenReturn(false);
        controller.update(gui);
        Mockito.verify(hero, Mockito.never()).takeDamage(Mockito.anyInt(), Mockito.any());

        // Spike activated
        Mockito.when(mockSpike.justActivated()).thenReturn(true);
        controller.update(gui);
        Mockito.verify(hero, Mockito.times(1)).takeDamage(1, HealthChangeCause.DAMAGE_TRAP);

        // Verify map update was called to tick the spike timer
        Mockito.verify(map, Mockito.atLeastOnce()).update(Mockito.anyLong());
    }

}
