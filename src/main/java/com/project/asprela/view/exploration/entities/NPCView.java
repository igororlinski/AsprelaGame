package com.project.asprela.view.exploration.entities;

import com.project.asprela.model.entities.NPC;
import com.project.asprela.ui.GUI;

public class NPCView implements EntityView<NPC> {
    @Override
    public void draw(int x, int y, NPC npc, GUI gui) {
        gui.drawNPC(x, y, npc.getSymbol(), npc.getColor().toLanterna());
    }
}
