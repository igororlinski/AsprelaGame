package com.project.asprela.view.exploration.entities;

import com.project.asprela.model.entities.*;
import com.project.asprela.model.map.Map;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class ExplorationViewTest {

    private GUI gui;
    private Exploration model;
    private ExplorationView view;
    private Hero hero;
    private Map map;
    private List<Entity> entities;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(10);
        when(gui.getHeight()).thenReturn(10);

        hero = new Hero(5, 5, 'H', null);
        map = new Map(10, 10);

        entities = new ArrayList<>();
        entities.add(hero);

        model = mock(Exploration.class);
        when(model.getHero()).thenReturn(hero);
        when(model.getMap()).thenReturn(map);
        when(model.getEntities()).thenReturn(entities);
        when(model.getAdjacentInteractables()).thenReturn(List.of());

        view = new ExplorationView(model, gui);
    }

    @Test
    void entityOutsideCameraNotDrawn() throws IOException {
        GUI gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(3);
        when(gui.getHeight()).thenReturn(3);

        Exploration model = mock(Exploration.class);

        Map map = new Map(10, 10);

        Hero hero = new Hero(0, 0, '@', EntityColor.WHITE);
        Enemy enemyOutsideView = new Enemy(50, 50, 'E', EntityColor.RED, 1);

        when(model.getMap()).thenReturn(map);
        when(model.getHero()).thenReturn(hero);
        when(model.getEntities()).thenReturn(List.of(enemyOutsideView));
        when(model.getAdjacentInteractables()).thenReturn(List.of());

        ExplorationView view = new ExplorationView(model, gui);

        view.draw(gui);

        verify(gui, never()).drawEnemy(anyInt(), anyInt(), anyChar(), any());
    }

}
