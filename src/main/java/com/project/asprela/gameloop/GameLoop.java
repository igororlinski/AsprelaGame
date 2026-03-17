package com.project.asprela.gameloop;

import com.project.asprela.states.GameState;
import com.project.asprela.states.StateManager;
import com.project.asprela.ui.GUI;

public class GameLoop {

    private final GUI gui;
    private final StateManager stateManager;

    public GameLoop(GUI gui, StateManager stateManager) {
        this.gui = gui;
        this.stateManager = stateManager;
    }

    public void run() {
        try {
            while (true) {
                stateManager.update();
                stateManager.render();

                GameState current = stateManager.getCurrentState();
                GameState next = current.getNextState();

                if (next == null) break;
                if (next != current) stateManager.setState(next);

                Thread.sleep(40);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            try {
                gui.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
