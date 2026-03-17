package com.project.asprela.model.dialogue;

import com.project.asprela.model.entities.Dialogue;
import com.project.asprela.model.entities.DialogueOption;
import com.project.asprela.model.entities.NPC;

public class DialogueModel {
    private final NPC npc;
    private Dialogue dialogue;
    private int currentLineIndex = 0;
    private boolean isFinished = false;

    public DialogueModel(NPC npc) {
        this.npc = npc;
        this.dialogue = npc.getDialogue();
    }

    public String getCurrentText() {
        if (isShowingOptions()) return "Choose wisely...";
        return dialogue.getLine(currentLineIndex);
    }

    // ran out of text but have options available
    public boolean isShowingOptions() {
        return currentLineIndex >= dialogue.getLength()
                && dialogue.hasOptions();
    }

    public void nextLine() {
        if (isShowingOptions()) return;
        currentLineIndex++;
        if (currentLineIndex >= dialogue.getLength() && !dialogue.hasOptions()) {
            isFinished = true;
        }
    }

    public void setCurrentDialogue(Dialogue dialogueSet) {
        this.dialogue = dialogueSet;
        this.currentLineIndex = 0;
    }

    public DialogueOption getOption(int index) {
        if (isShowingOptions() && index >= 0 && index < dialogue.getOptions().size()) {
            return dialogue.getOptions().get(index);
        }
        return null;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public Dialogue getDialogue() {
        return dialogue;
    }

    public String getSpeakerName() {
        return npc.getName();
    }

    public void forceFinish() {
        this.isFinished = true;
    }
}