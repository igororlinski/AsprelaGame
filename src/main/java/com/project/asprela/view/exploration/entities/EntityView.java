package com.project.asprela.view.exploration.entities;

import com.project.asprela.ui.GUI;
import com.project.asprela.model.entities.Entity;

public interface EntityView<T extends Entity> {
    void draw(int x, int y, T element, GUI gui);
}