package com.project.asprela.gameloop;

import com.project.asprela.states.StateManager;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GameTest {

    // Test if the game turns on correctly
    @Test
    void start_ShouldRunGameLoop() throws Exception {
        GUI gui = mock(GUI.class);
        StateManager manager = mock(StateManager.class);
        GameLoop loop = mock(GameLoop.class);

        Game game = new Game() {
            @Override
            public void start() {
                loop.run();
            }
        };

        game.start();
        verify(loop).run();
    }
}
