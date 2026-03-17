package com.project.asprela.states;

import com.project.asprela.ui.GUI;

public class StateManager {

    private GameState currentState;

    public StateManager(GameState initialState) {
        this.currentState = initialState;
        currentState.enter();
    }

    public void setState(GameState newState) {
        currentState = newState;
        currentState.enter();
    }

    public void update() {
        if (currentState != null)
            currentState.update();
    }

    public void render() {
        if (currentState != null)
            currentState.render();
    }

    public GameState getCurrentState() {
        return currentState;
    }

}
