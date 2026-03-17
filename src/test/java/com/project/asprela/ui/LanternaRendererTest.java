/*
package com.project.asprela.ui;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;

class LanternaRendererTest {
    Renderer renderer;
    Screen screen;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        renderer = new Renderer(screen);
    }

    @Test
    void testDrawCharacter() {
        TextCharacter tc = new TextCharacter('@', TextColor.ANSI.RED, TextColor.ANSI.BLACK);

        renderer.drawCharacter(2, 3, tc);

        Mockito.verify(screen).setCharacter(2, 3, tc);
    }

    @Test
    void testDrawColored() {
        renderer.drawColored(1, 1, 'A', TextColor.ANSI.GREEN);

        TextCharacter expected = new TextCharacter('A', TextColor.ANSI.GREEN, TextColor.ANSI.DEFAULT);

        Mockito.verify(screen).setCharacter(1, 1, expected);
    }

    @Test
    void drawString() {
        TextColor fg = TextColor.ANSI.WHITE;
        TextColor bg = TextColor.ANSI.BLUE;
        renderer.drawString(1, 1, "test", fg, bg);

        Mockito.verify(screen).setCharacter(1, 1, new TextCharacter('t', fg, bg));
        Mockito.verify(screen).setCharacter(2, 1, new TextCharacter('e', fg, bg));
        Mockito.verify(screen).setCharacter(3, 1, new TextCharacter('s', fg, bg));
        Mockito.verify(screen).setCharacter(4, 1, new TextCharacter('t', fg, bg));
    }

    @Test
    void testClear() {
        renderer.clear();
        Mockito.verify(screen).clear();
    }

    @Test
    void testFlush() throws Exception {
        renderer.flush();
        Mockito.verify(screen).refresh();
    }

}*/

//package com.project.asprela.ui;
//
//import com.googlecode.lanterna.screen.Screen;
//import com.googlecode.lanterna.TextCharacter;
//import com.googlecode.lanterna.TextColor;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import org.mockito.Mockito;
//
//class LanternaRendererTest {
//    Renderer renderer;
//    Screen screen;
//
//    @BeforeEach
//    void setUp() {
//        screen = Mockito.mock(Screen.class);
//        renderer = new Renderer(screen);
//    }
//
//    @Test
//    void testDrawCharacter() {
//        TextCharacter tc = new TextCharacter('@', TextColor.ANSI.RED, TextColor.ANSI.BLACK);
//
//        renderer.drawCharacter(2, 3, tc);
//
//        Mockito.verify(screen).setCharacter(2, 3, tc);
//    }
//
//    @Test
//    void testDrawColored() {
//        renderer.drawColored(1, 1, 'A', TextColor.ANSI.GREEN);
//
//        TextCharacter expected = new TextCharacter('A', TextColor.ANSI.GREEN, TextColor.ANSI.DEFAULT);
//
//        Mockito.verify(screen).setCharacter(1, 1, expected);
//    }
//
//    @Test
//    void drawString() {
//        TextColor fg = TextColor.ANSI.WHITE;
//        TextColor bg = TextColor.ANSI.BLUE;
//        renderer.drawString(1, 1, "test", fg, bg);
//
//        Mockito.verify(screen).setCharacter(1, 1, new TextCharacter('t', fg, bg));
//        Mockito.verify(screen).setCharacter(2, 1, new TextCharacter('e', fg, bg));
//        Mockito.verify(screen).setCharacter(3, 1, new TextCharacter('s', fg, bg));
//        Mockito.verify(screen).setCharacter(4, 1, new TextCharacter('t', fg, bg));
//    }
//
//    @Test
//    void testClear() {
//        renderer.clear();
//        Mockito.verify(screen).clear();
//    }
//
//    @Test
//    void testFlush() throws Exception {
//        renderer.flush();
//        Mockito.verify(screen).refresh();
//    }
//
//}