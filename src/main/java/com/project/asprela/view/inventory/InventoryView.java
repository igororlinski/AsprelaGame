package com.project.asprela.view.inventory;

import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

import java.io.IOException;

public class InventoryView {

    private final Hero hero;

    public InventoryView(Hero hero) {
        this.hero = hero;
    }

    public void draw(GUI gui) throws IOException {
        gui.drawInventory(hero.getInventory());
        gui.refresh();
    }
}
