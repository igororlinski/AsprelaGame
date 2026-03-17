package com.project.asprela.model.entities;

public class DialogueOption {
    private final String text;
    private final Dialogue dialogue;
    private final Item reward;

    public DialogueOption(String text, Dialogue dialogue, Item reward) {
        this.text = text;
        this.dialogue = dialogue;
        this.reward = reward;
    }

    // helper constructor for no reward
    public DialogueOption(String text, Dialogue nextDialogue) {
        this(text, nextDialogue, null);
    }

    public String getText() {
        return text;
    }
    public Dialogue getDialogue() {
        return dialogue;
    }
    public Item getReward() {
        return reward;
    }

}
