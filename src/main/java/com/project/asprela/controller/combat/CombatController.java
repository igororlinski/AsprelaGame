package com.project.asprela.controller.combat;

import com.project.asprela.model.combat.Combat;
import com.project.asprela.model.combat.CombatPhase;
import com.project.asprela.model.entities.Entity;
import com.project.asprela.ui.GUI;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class CombatController {
    private final Combat model;
    private final List<Entity> entities;
    private final Random random = new Random();
    private boolean waitingForRelease = false;

    public CombatController(Combat model, List<Entity> entities) {
        this.model = model;
        this.entities = entities;
    }

    public void update(GUI gui) throws IOException {
        switch (model.getPhase()) {
            case START -> startRound();
            case MASHING -> updateMashing(gui);
            case PLAYER_RESULT -> updatePlayerResult(gui);
            case ENEMY_ATTACK -> updateEnemyAttack(gui);
        }
    }

    private void startRound() {
        char targetKey = "abcdefghijklmnopqrstuvwxyz".charAt(random.nextInt(26));
        double duration = model.getRemainingTime();
        int requiredPresses = model.generateRequiredPresses(model.getEnemy().getLevel());
        model.startRound(targetKey, requiredPresses);
    }

    private void updateMashing(GUI gui) throws IOException {
        String input = gui.readNextChar();

        if (input == null) {
            waitingForRelease = false;
        } else if (!waitingForRelease && !input.isEmpty()) {
            model.registerPress(input.charAt(0));
            waitingForRelease = true;
        }

        if (model.getPressCount() >= 2 * model.getRequiredPresses()) {
            model.applyPlayerAttack();
            return;
        }

        if (model.getRemainingTime() <= 0) {
            model.applyPlayerAttack();
        }
    }

    private void updatePlayerResult(GUI gui) throws IOException {
        if (gui.getNextAction() == GUI.ACTION.SELECT) {
            model.nextPhase();
        }
    }

    private void updateEnemyAttack(GUI gui) throws IOException {
        model.applyEnemyAttack(1);
        if (gui.getNextAction() == GUI.ACTION.SELECT) {
            model.nextPhase();
        }
    }

    public boolean isCombatFinished() { return model.isCombatFinished(); }
    public Combat getModel() { return model; }
    public List<Entity> getEntities() { return entities; }
}
