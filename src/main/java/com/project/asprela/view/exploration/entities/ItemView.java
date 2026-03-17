package com.project.asprela.view.exploration.entities;

import com.project.asprela.model.entities.Item;
import com.project.asprela.ui.GUI;

public class ItemView implements EntityView<Item> {
    @Override
    public void draw(int x, int y, Item item, GUI gui) {
        gui.drawItem(x, y, item.getSymbol(), item.getColor().toLanterna());
    }
}
