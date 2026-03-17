package com.project.asprela.view.exploration.entities;

import com.project.asprela.model.entities.Enemy;
import com.project.asprela.ui.GUI;

public class EnemyView implements EntityView<Enemy> {
    @Override
    public void draw(int x, int y, Enemy enemy, GUI gui) {
        gui.drawEnemy(x, y, enemy.getSymbol(), enemy.getColor().toLanterna());
    }
}

