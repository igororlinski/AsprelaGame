package com.project.asprela.states;

public interface GameState {
    void enter();
    void update();
    void render();

    GameState getNextState();
}
