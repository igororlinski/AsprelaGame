package com.project.asprela.states;

import com.project.asprela.controller.dialogue.DialogueController;
import com.project.asprela.model.dialogue.DialogueModel;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.model.entities.NPC;
import com.project.asprela.ui.GUI;
import com.project.asprela.view.dialogue.DialogueView;

import java.io.IOException;
import java.util.List;
import com.project.asprela.model.entities.Entity;

public class DialogueState implements GameState {

    private final GUI gui;
    private final GameState previousState;
    private final DialogueModel model;
    private final DialogueController controller;
    private final DialogueView view;
    private GameState nextState;

    public DialogueState(GUI gui, Hero hero, NPC npc, GameState previousState, List<Entity> entities) {
        this.gui = gui;
        this.previousState = previousState;
        this.nextState = this;

        // Init MVC
        this.model = new DialogueModel(npc);
        this.controller = new DialogueController(model, hero);
        this.view = new DialogueView(model);
    }

    @Override
    public void update() {
        try {
            controller.update(gui);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Check if dialogue is finished
        if (model.isFinished()) {
            // Return to the previous state (Exploration)
            nextState = previousState;
            // Important: Reset previous state logic if needed (e.g. clear inputs)
            previousState.enter();
        }
    }

    @Override
    public void render() {
        // Render the dialogue overlay on top
        view.draw(gui);

        try {
            gui.refresh();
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