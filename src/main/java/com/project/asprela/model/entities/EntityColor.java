package com.project.asprela.model.entities;

import com.googlecode.lanterna.TextColor;

public enum EntityColor {
    RED,
    GREEN,
    BLUE,
    CYAN,
    YELLOW,
    WHITE,
    BLACK,
    MAGENTA,
    RED_BRIGHT,
    GREEN_BRIGHT,
    BLUE_BRIGHT,
    CYAN_BRIGHT,
    YELLOW_BRIGHT,
    WHITE_BRIGHT,
    BLACK_BRIGHT,
    MAGENTA_BRIGHT;

    public TextColor toLanterna() {
        return switch (this) {
            case RED -> TextColor.ANSI.RED;
            case GREEN -> TextColor.ANSI.GREEN;
            case BLUE -> TextColor.ANSI.BLUE;
            case CYAN -> TextColor.ANSI.CYAN;
            case YELLOW -> TextColor.ANSI.YELLOW;
            case WHITE -> TextColor.ANSI.WHITE;
            case MAGENTA -> TextColor.ANSI.MAGENTA;
            case BLACK -> TextColor.ANSI.BLACK;
            case RED_BRIGHT -> TextColor.ANSI.RED_BRIGHT;
            case GREEN_BRIGHT -> TextColor.ANSI.GREEN_BRIGHT;
            case BLUE_BRIGHT -> TextColor.ANSI.BLUE_BRIGHT;
            case CYAN_BRIGHT -> TextColor.ANSI.CYAN_BRIGHT;
            case YELLOW_BRIGHT -> TextColor.ANSI.YELLOW_BRIGHT;
            case WHITE_BRIGHT -> TextColor.ANSI.WHITE_BRIGHT;
            case MAGENTA_BRIGHT -> TextColor.ANSI.MAGENTA_BRIGHT;
            case BLACK_BRIGHT -> TextColor.ANSI.BLACK_BRIGHT;
        };
    }
}
