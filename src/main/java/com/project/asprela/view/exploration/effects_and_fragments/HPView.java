package com.project.asprela.view.exploration.effects_and_fragments;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.designpatternutility.HeroListener;
import com.project.asprela.model.entities.HealthChangeCause;
import com.project.asprela.ui.GUI;

import static java.lang.System.exit;

public class HPView implements HeroListener {

    private final GUI gui;
    private final HPState hpState;

    public HPView(GUI gui, HPState hpState) {
        this.gui = gui;
        this.hpState = hpState;
    }

    @Override
    public void onHealthChanged(int newHealth, int maxHealth, HealthChangeCause cause) {
        switch (cause) {
            case DAMAGE_TRAP -> hpState.flash(TextColor.ANSI.GREEN_BRIGHT);
            case DAMAGE_ENEMY -> hpState.flash(TextColor.ANSI.RED_BRIGHT);
            case HEAL -> hpState.flash(TextColor.ANSI.MAGENTA_BRIGHT);
        }
    }

    @Override
    public void onHeroDeath() {
        gui.drawDeath();

        try {
            gui.refresh();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        exit(0);
    }
}
