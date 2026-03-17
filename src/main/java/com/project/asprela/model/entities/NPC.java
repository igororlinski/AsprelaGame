package com.project.asprela.model.entities;

public class NPC extends Entity  {
    private final Dialogue dialogue;
    private final String name;

    public NPC(int x, int y, char symbol, EntityColor color, String name, Dialogue dialogue) {
        super(x, y, symbol, color);
        this.dialogue = dialogue;
        this.name = name;
    }

    public Dialogue getDialogue() {
        return dialogue;
    }
    @Override
    public InteractionResult interact(Hero hero) {
        return InteractionResult.DIALOGUE;
    }

    public String getName() {
        return name;
    }
}
