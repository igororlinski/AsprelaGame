package com.project.asprela.gameloop;

import com.project.asprela.states.StateManager;
import com.project.asprela.ui.GUI;


public class Game {

    private final GUI gui;
    private final StateManager stateManager;

    public Game() throws Exception {
        GameInitializer initializer = new GameInitializer();
        this.gui = initializer.getGui();
        this.stateManager = initializer.getStateManager();
    }

    public void start() {
        new GameLoop(gui, stateManager).run();
    }
}