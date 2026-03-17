package com.project.asprela.view.exploration.effects_and_fragments;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.model.entities.HealthChangeCause;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.view.exploration.effects_and_fragments.HPState;
import com.project.asprela.view.exploration.effects_and_fragments.HPView;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HeroHPTest {

    @Test
    void enemyDamage_triggersRedFlash() {
        HPState state = mock(HPState.class);
        HPView view = new HPView(mock(), state);

        Hero hero = new Hero(0,0,'@', null);
        hero.addListener(view);

        hero.takeDamage(1, HealthChangeCause.DAMAGE_ENEMY);

        verify(state).flash(TextColor.ANSI.RED_BRIGHT);
    }

    @Test
    void trapDamage_triggersGreenFlash() {
        HPState state = mock(HPState.class);
        HPView view = new HPView(mock(), state);

        Hero hero = new Hero(0,0,'@', null);
        hero.addListener(view);

        hero.takeDamage(1, HealthChangeCause.DAMAGE_TRAP);

        verify(state).flash(TextColor.ANSI.GREEN_BRIGHT);
    }

    @Test
    void heal_triggersMagentaFlash() {
        HPState state = mock(HPState.class);
        HPView view = new HPView(mock(), state);

        Hero hero = new Hero(0,0,'@', null);
        hero.addListener(view);

        hero.heal(1);

        verify(state).flash(TextColor.ANSI.MAGENTA_BRIGHT);
    }

    @Test
    void heartColorPhaseCycles() throws InterruptedException {
        HPState state = new HPState();
        state.flash(TextColor.ANSI.GREEN);

        TextColor firstPhase = state.getHeartColor();
        Thread.sleep(310);
        TextColor secondPhase = state.getHeartColor();

        assertNotEquals(firstPhase, secondPhase);
    }

}
