package com.project.asprela.view.exploration.effects_and_fragments;

import com.googlecode.lanterna.TextColor;

public class HPState {

    private long highlightUntil = 0;
    private TextColor activeColor = TextColor.ANSI.RED;

    public void flash(TextColor color) {
        this.activeColor = color;
        this.highlightUntil = System.currentTimeMillis() + 1500;
    }

    public TextColor getHeartColor() {
        long now = System.currentTimeMillis();

        if (now > highlightUntil) {
            return TextColor.ANSI.RED;
        }

        long phase = (now / 300) % 2;
        return phase == 0 ? activeColor : TextColor.ANSI.RED;
    }
}
