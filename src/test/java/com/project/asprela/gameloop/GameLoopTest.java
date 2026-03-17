package com.project.asprela.gameloop;

import com.project.asprela.states.GameState;
import com.project.asprela.states.StateManager;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameLoopTest {

    private GUI gui;
    private StateManager stateManager;
    private GameLoop loop;

    @BeforeEach
    void setUp()  {
        gui = mock(GUI.class);
        stateManager = mock(StateManager.class);
        loop = new GameLoop(gui, stateManager);
    }

    @Test
    void run_ShouldCallUpdateRenderAndClose_WhenNextStateIsNull() throws Exception {
        GameState current = mock(GameState.class);
        when(stateManager.getCurrentState()).thenReturn(current);
        when(current.getNextState()).thenReturn(null);
        doNothing().when(gui).close();

        loop.run();

        InOrder inOrder = inOrder(stateManager, gui);
        inOrder.verify(stateManager).update();
        inOrder.verify(stateManager).render();
        inOrder.verify(gui).close();

        verify(stateManager, never()).setState(any());
    }

    @Test
    void run_ShouldHandleGuiCloseException() throws Exception  {
        GameState current = mock(GameState.class);
        when(stateManager.getCurrentState()).thenReturn(current);
        when(current.getNextState()).thenReturn(null);

        doThrow(new RuntimeException("GUI failed to close")).when(gui).close();

        assertDoesNotThrow(() -> loop.run());
        verify(gui).close();
    }

    @Test
    void run_ShouldHandleNextStateSameAsCurrent() throws Exception {
        GameState current = mock(GameState.class);

        when(stateManager.getCurrentState())
                .thenReturn(current);
        when(current.getNextState())
                .thenReturn(current)
                .thenReturn(null);

        doNothing().when(gui).close();

        loop.run();

        verify(stateManager, atLeast(1)).update();
        verify(stateManager, atLeast(1)).render();
        verify(gui).close();

        verify(stateManager, never()).setState(any());
    }

}
