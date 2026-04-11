package com.project.asprela.gameloop;

import com.project.asprela.controller.exploration.EntityLoader;
import com.project.asprela.controller.exploration.MapLoader;
import com.project.asprela.model.entities.*;
import com.project.asprela.model.map.Map;
import com.project.asprela.states.ExplorationState;
import com.project.asprela.states.StateManager;
import com.project.asprela.ui.LanternaRenderer;
import com.project.asprela.ui.GUI;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.TerminalSize;
import com.project.asprela.model.entities_factory.EntityFactory;
import com.project.asprela.model.entities_factory.LanternaEntityFactory;
import com.project.asprela.view.exploration.effects_and_fragments.HPView;

import java.util.ArrayList;
import java.util.List;

public class GameInitializer {

    private final GUI gui;
    private final StateManager stateManager;

    public GameInitializer() throws Exception {
        Screen screen = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(40, 20))
                .createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);
        this.gui = new LanternaRenderer(screen);

        EntityFactory factory = new LanternaEntityFactory();
        EntityLoader loader = new EntityLoader(factory);
        List<Entity> entities = loader.load();

        Map map = MapLoader.load();

        Hero hero = entities.stream()
                .filter(e -> e instanceof Hero)
                .map(e -> (Hero) e)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Hero not found in entities file"));

        List<Entity> otherEntities = new ArrayList<>(entities);

        hero.addToInventory(new Item(0, 0, '/', "Sword", EntityColor.CYAN));

        hero.addListener(new HPView(gui, hero.getHpState()));

        Exploration model = new Exploration(map, hero, otherEntities);
        ExplorationState state = new ExplorationState(gui, model);
        hero.addListener(state.getView().getNotificationView());
        this.stateManager = new StateManager(state);
    }

    public GUI getGui() {
        return gui;
    }

    public StateManager getStateManager() {
        return stateManager;
    }
}
