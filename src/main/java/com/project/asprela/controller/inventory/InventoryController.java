package com.project.asprela.controller.inventory;

import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

import java.io.IOException;

public class InventoryController {

    private boolean exitRequested;

    public void update(GUI gui) throws IOException {
        GUI.ACTION action = gui.getNextAction();

        if (action == GUI.ACTION.QUIT ||
                action == GUI.ACTION.SELECT ||
                action == GUI.ACTION.INVENTORY) {
            exitRequested = true;
        }
    }

    public boolean isExitRequested() {
        return exitRequested;
    }
}

