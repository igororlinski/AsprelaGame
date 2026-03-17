package com.project.asprela.controller.exploration;

import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Exploration;
import com.project.asprela.model.entities.HealthChangeCause;
import com.project.asprela.model.entities.InteractionResult;
import com.project.asprela.model.map.SpikeTile;
import com.project.asprela.model.map.Tile;
import com.project.asprela.ui.GUI;
import com.project.asprela.userinput.Command;
import com.project.asprela.userinput.InputHandler;

import java.io.IOException;
import java.util.List;

public class ExplorationController {

    private final Exploration model;
    private final InputHandler inputHandler;
    private boolean exitRequested;
    private boolean openInventory;
    private InteractionResult interaction = InteractionResult.NONE;
    private Entity interactedEntity;

    public ExplorationController(Exploration model) {
        this.model = model;
        this.inputHandler = new InputHandler(
                model.getMap(),
                model.getHero(),
                model.getEntities()
        );
    }

    public void update(GUI gui) throws IOException {
        spikeUpdate();

        GUI.ACTION action = gui.getNextAction();

        Command cmd = inputHandler.handleAction(action);
        if (cmd != null)
            cmd.execute();

        if (inputHandler.shouldOpenInventory()) {
            openInventory = true;
        }

        if (inputHandler.shouldInteract()) {
            List<Entity> adjacent = getModel().getAdjacentInteractables();

            if (!adjacent.isEmpty()) {
                Entity target = adjacent.get(0);
                InteractionResult result = target.interact(getModel().getHero());

                interaction = result;
                interactedEntity = target;
            }
        }

        if (inputHandler.shouldExit()) {
            exitRequested = true;
        }
    }

    private void spikeUpdate() {
        long now = System.currentTimeMillis();
        model.getMap().update(now);

        int hx = model.getHero().getX();
        int hy = model.getHero().getY();

        Tile tile = model.getMap().getTile(hx, hy);
        if (tile instanceof SpikeTile spike) {
            if (spike.justActivated()) {
                model.getHero().takeDamage(1, HealthChangeCause.DAMAGE_TRAP);
            }
        }
    }
    public boolean isExitRequested() {
        return exitRequested;
    }

    public boolean shouldOpenInventory() {
        return openInventory;
    }

    public void resetInventoryRequest() {
        openInventory = false;
    }

    public InteractionResult shouldInteract() {
        return interaction;
    }

    public Entity getInteractedEntity() {
        return interactedEntity;
    }

    public void resetInteractionResult() {
        interaction = InteractionResult.NONE;
        interactedEntity = null;
    }

    public Exploration getModel() {
        return model;
    }
}

