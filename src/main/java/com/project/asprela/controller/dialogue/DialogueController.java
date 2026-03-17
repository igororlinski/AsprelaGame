package com.project.asprela.controller.dialogue;

import com.project.asprela.model.dialogue.DialogueModel;
import com.project.asprela.model.entities.DialogueOption;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.ui.GUI;

import java.io.IOException;

public class DialogueController {
    private final DialogueModel model;
    private final Hero hero;

    public DialogueController(DialogueModel model, Hero hero) {
        this.model = model;
        this.hero = hero;
    }

    public void update(GUI gui) throws IOException {
        GUI.ACTION action = gui.getNextAction();

        //reading text
        if (!model.isShowingOptions()) {
            if (action == GUI.ACTION.SELECT || action == GUI.ACTION.INTERACT) {
                model.nextLine();
            }
        } //choosing an option
        else{
            if (action == GUI.ACTION.UP) {
                selectOption(0);
            } else if (action == GUI.ACTION.DOWN) {
                selectOption(1);
            } else if (action == GUI.ACTION.RIGHT) {
                selectOption(2);
            }
        }

        // quitting early with Escape
        if (action == GUI.ACTION.QUIT) {
            model.forceFinish();
        }
    }

    private void selectOption(int index) {
        DialogueOption option = model.getOption(index);
        if (option == null) return;

        // Give item (if any)
        if (option.getReward() != null) {
            hero.addToInventory(option.getReward());
        }

        // Advance dialogue
        model.setCurrentDialogue(option.getDialogue());
    }
}