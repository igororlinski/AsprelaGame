package com.project.asprela.view.exploration.effects_and_fragments;

import com.googlecode.lanterna.TextColor;
import com.project.asprela.view.exploration.effects_and_fragments.HPState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HPStateTest {

    @Test
    void getHeartColor_alternatesDuringFlash() throws InterruptedException {
        HPState state = new HPState();
        state.flash(TextColor.ANSI.GREEN);

        boolean sawActive = false;
        boolean sawRed = false;

        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < 500) {
            TextColor c = state.getHeartColor();
            if (c.equals(TextColor.ANSI.GREEN)) sawActive = true;
            if (c.equals(TextColor.ANSI.RED)) sawRed = true;
            if (sawActive && sawRed) break;
            Thread.sleep(50);
        }

        assertTrue(sawActive, "Should have active color during flash phase");
        assertTrue(sawRed, "Should alternate with RED during flash phase");
    }

    @Test
    void flash_multipleFlashesOverwritePrevious() throws InterruptedException {
        HPState state = new HPState();
        state.flash(TextColor.ANSI.GREEN);

        Thread.sleep(100);
        state.flash(TextColor.ANSI.MAGENTA);
        TextColor color = state.getHeartColor();
        assertTrue(color.equals(TextColor.ANSI.MAGENTA) || color.equals(TextColor.ANSI.RED));
    }

    @Test
    void getHeartColor_returnsRedAfterFlashExpires() throws InterruptedException {
        HPState state = new HPState();
        state.flash(TextColor.ANSI.GREEN);

        Thread.sleep(1600);
        assertEquals(TextColor.ANSI.RED, state.getHeartColor());
    }
}
