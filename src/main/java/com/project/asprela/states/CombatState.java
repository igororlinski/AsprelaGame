package com.project.asprela.states;

import com.project.asprela.controller.combat.CombatController;
import com.project.asprela.model.combat.Combat;
import com.project.asprela.model.entities.Enemy;
import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;
import com.project.asprela.view.combat.CombatView;
import com.project.asprela.view.exploration.effects_and_fragments.HPState;
import com.project.asprela.view.exploration.effects_and_fragments.HPView;

import java.io.IOException;
import java.util.List;

public class CombatState implements GameState {

    private final CombatController controller;
    private final CombatView view;
    private final GUI gui;
    private final GameState returnState;

    private GameState nextState;

    public CombatState(GUI gui, Hero hero, Enemy enemy, GameState returnState, List<Entity> entities) {
        this.gui = gui;

        Combat combatModel = new Combat(hero, enemy);
        this.controller = new CombatController(combatModel, entities);
        this.view = new CombatView(controller);
        this.returnState = returnState;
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

        if (controller.isCombatFinished()) {
            if (!controller.getModel().getEnemy().isAlive()) {
                controller.getEntities().remove(controller.getModel().getEnemy());
            }
            nextState = returnState;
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
