package com.project.asprela.states;

import com.project.asprela.controller.exploration.ExplorationController;
import com.project.asprela.model.entities.*;
import com.project.asprela.ui.GUI;
import com.project.asprela.view.exploration.effects_and_fragments.HPState;
import com.project.asprela.view.exploration.effects_and_fragments.HPView;
import com.project.asprela.view.exploration.entities.ExplorationView;

import java.io.IOException;

public class ExplorationState implements GameState {

    private final ExplorationController controller;
    private final ExplorationView view;
    private final GUI gui;
    private GameState nextState;

    public ExplorationState(GUI gui, Exploration model) {
        this.gui = gui;

        this.controller = new ExplorationController(model);
        this.view = new ExplorationView(model, gui);
        this.nextState = this;
    }

    @Override
    public void update() {
        try {
            controller.update(gui);
        } catch (IOException e) {
            e.printStackTrace();
            nextState = null;
            return;
        }

        if (controller.isExitRequested()) {
            nextState = null;
        }

        if (controller.shouldOpenInventory()) {
            controller.resetInventoryRequest();
            nextState = new InventoryState(
                    gui,
                    controller.getModel().getHero(),
                    this
            );
        }

        if (controller.shouldInteract() != InteractionResult.NONE) {
            switch (controller.shouldInteract()) {
                case PICKED_UP -> { Entity item = controller.getInteractedEntity();
                    if (item instanceof Item) {
                        controller.getModel().getHero().addToInventory((Item) item);
                        controller.getModel().getEntities().remove(item);
                    }
                }
                case COMBAT -> {
                    Entity e = controller.getInteractedEntity();
                    if (e instanceof Enemy enemy)
                        nextState = new CombatState(gui, controller.getModel().getHero(), enemy, this, controller.getModel().getEntities());
                }
                case DIALOGUE -> { Entity entity = controller.getInteractedEntity();
                    if (entity instanceof NPC npc)
                        nextState = new DialogueState(gui, controller.getModel().getHero(), npc, this, controller.getModel().getEntities());
                }
            }
            controller.resetInteractionResult();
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

    public ExplorationView getView() {
        return view;
    }
}

