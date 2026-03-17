package com.project.asprela.view.combat;

import com.project.asprela.controller.combat.CombatController;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

import java.io.IOException;

public class CombatView {

    private final CombatController controller;

    public CombatView(CombatController controller) {
        this.controller = controller;
    }

    public void draw(GUI gui) throws IOException {
        gui.clear();
        switch (controller.getModel().getPhase()) {
            case MASHING -> gui.drawCombatMashing(
                    controller.getModel().getTargetKey(),
                    controller.getModel().getPressCount(),
                    controller.getModel().getRequiredPresses(),
                    controller.getModel().getRemainingTime()
            );
            case ENEMY_ATTACK -> gui.drawEnemyAttack(1, controller.getModel().getHero().getHealth());
            case PLAYER_RESULT -> gui.drawCombatResult(
                    controller.getModel().isCriticalHit(),
                    controller.getModel().getPressCount() >= controller.getModel().getRequiredPresses(),
                    controller.getModel().getEnemy().getMaxHealth(),
                    controller.getModel().getEnemy().getHealth(),
                    controller.getModel().getHero().getHealth(),
                    controller.getModel().getLastDamageDealt()
            );
        }

        gui.drawHearts(controller.getModel().getHero().getMaxHealth(), 0, controller.getModel().getHero().getHealth(), controller.getModel().getHero().getHpState().getHeartColor());

        gui.refresh();
    }
}
