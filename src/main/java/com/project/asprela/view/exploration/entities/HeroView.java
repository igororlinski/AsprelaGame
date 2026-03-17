package com.project.asprela.view.exploration.entities;

import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

public class HeroView implements EntityView<Hero> {
    @Override
    public void draw(int x, int y, Hero hero, GUI gui) {
        gui.drawHero(x, y, hero.getSymbol(), hero.getColor().toLanterna());
    }
}
