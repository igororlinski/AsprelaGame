package com.project.asprela.state;

import com.project.asprela.controller.inventory.InventoryController;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.states.GameState;
import com.project.asprela.states.InventoryState;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryStateTest {

    @Test
    void testInventoryStaysWithoutExit() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        GameState previous = mock(GameState.class);

        InventoryState state = new InventoryState(gui, hero, previous);
        state.enter();

        state.update();

        assertEquals(state, state.getNextState());
    }

    @Test
    void testInventoryEnterResetsNextStateToSelf() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        GameState previous = mock(GameState.class);

        InventoryState state = new InventoryState(gui, hero, previous);

        state.enter();

        assertSame(state, state.getNextState());
    }

    @Test
    void testUpdateHandlesControllerExceptions() throws Exception {
        GUI gui = mock(GUI.class);
        doThrow(new IOException()).when(gui).readNextChar();

        Hero hero = mock(Hero.class);
        GameState previous = mock(GameState.class);

        InventoryState state = new InventoryState(gui, hero, previous);
        state.enter();

        assertDoesNotThrow(state::update);
    }

    @Test
    void testInventoryStaysActiveWithoutExit() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        GameState previous = mock(GameState.class);

        InventoryState state = new InventoryState(gui, hero, previous);
        state.enter();

        state.update();

        assertSame(state, state.getNextState());
    }

}
