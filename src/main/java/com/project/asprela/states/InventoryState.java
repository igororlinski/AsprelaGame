package com.project.asprela.states;

import com.project.asprela.controller.inventory.InventoryController;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;
import com.project.asprela.view.inventory.InventoryView;

import java.io.IOException;

public class InventoryState implements GameState {

    private final InventoryController controller;
    private final InventoryView view;
    private final GUI gui;

    private GameState previousState;
    private GameState nextState;

        public InventoryState(GUI gui, Hero hero, GameState previousState) {
        this.gui = gui;
        this.controller = new InventoryController();
        this.view = new InventoryView(hero);
        this.previousState = previousState;
    }

    @Override
    public void update() {
        try {
            controller.update(gui);
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (controller.isExitRequested()) {
            nextState = previousState;
        }
    }

    @Override
    public void render() {
        try {
            view.draw(gui);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public GameState getNextState() {
        return nextState;
    }

    @Override
    public void enter() {
        nextState = this;
    }
}
