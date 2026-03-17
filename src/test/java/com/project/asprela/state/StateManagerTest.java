package com.project.asprela.state;

import com.project.asprela.states.GameState;
import com.project.asprela.states.StateManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StateManagerTest {

    @Test
    void testStateManagerSetsAndEntersState() {
        GameState initial = mock(GameState.class);
        GameState next = mock(GameState.class);

        StateManager manager = new StateManager(initial);
        manager.setState(next);

        verify(initial).enter();
        verify(next).enter();
        assertEquals(next, manager.getCurrentState());
    }

    @Test
    void testUpdateDelegatesToCurrentState() {
        GameState state = mock(GameState.class);
        StateManager manager = new StateManager(state);

        manager.update();

        verify(state).update();
    }

    @Test
    void testRenderDelegatesToCurrentState() {
        GameState state = mock(GameState.class);
        StateManager manager = new StateManager(state);

        manager.render();

        verify(state).render();
    }

    @Test
    void testSetStateReplacesCurrentState() {
        GameState first = mock(GameState.class);
        GameState second = mock(GameState.class);

        StateManager manager = new StateManager(first);
        manager.setState(second);

        manager.update();

        verify(first, never()).update();
        verify(second).update();
    }

    @Test
    void testInitialStateIsCurrentState() {
        GameState initial = mock(GameState.class);

        StateManager manager = new StateManager(initial);

        assertSame(initial, manager.getCurrentState());
    }

}
