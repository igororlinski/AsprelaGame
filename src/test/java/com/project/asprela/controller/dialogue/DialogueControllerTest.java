package com.project.asprela.controller.dialogue;

import com.project.asprela.model.dialogue.DialogueModel;
import com.project.asprela.model.entities.*;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import org.mockito.Mockito;

public class DialogueControllerTest {
    private DialogueController controller;
    private DialogueModel model;
    private Hero hero;
    private GUI gui;

    @BeforeEach
    public void setup() {
        model = Mockito.mock(DialogueModel.class);
        hero = Mockito.mock(Hero.class);
        gui = Mockito.mock(GUI.class);
        controller = new DialogueController(model, hero);
    }

    @Test
    public void advancesText() throws IOException {
        // State: Reading text (not showing options)
        Mockito.when(model.isShowingOptions()).thenReturn(false);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.SELECT);

        controller.update(gui);

        Mockito.verify(model, Mockito.times(1)).nextLine();
    }

    @Test
    public void advancesText2() throws IOException {
        // State: Reading text (not showing options)
        Mockito.when(model.isShowingOptions()).thenReturn(false);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.INTERACT);

        controller.update(gui);

        Mockito.verify(model, Mockito.times(1)).nextLine();
    }

    @Test
    public void noOptionsWhenReading() throws IOException {
        // State: Reading text
        Mockito.when(model.isShowingOptions()).thenReturn(false);
        // User presses up
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        controller.update(gui);

        // no options or advance lines
        Mockito.verify(model, Mockito.never()).nextLine();
        Mockito.verify(model, Mockito.never()).getOption(Mockito.anyInt());
    }

    @Test
    public void selectOptionZero() throws IOException {
        // State: Showing options
        Mockito.when(model.isShowingOptions()).thenReturn(true);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        // Mock the option
        DialogueOption option = Mockito.mock(DialogueOption.class);
        Dialogue nextDialogue = Mockito.mock(Dialogue.class);
        Mockito.when(option.getDialogue()).thenReturn(nextDialogue);

        Mockito.when(model.getOption(0)).thenReturn(option);

        controller.update(gui);

        Mockito.verify(model).getOption(0);
        Mockito.verify(model).setCurrentDialogue(nextDialogue);
    }

    @Test
    public void selectOptionOne() throws IOException {
        // State: Showing options
        Mockito.when(model.isShowingOptions()).thenReturn(true);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.DOWN);

        // Mock the option
        DialogueOption option = Mockito.mock(DialogueOption.class);
        Dialogue nextDialogue = Mockito.mock(Dialogue.class);
        Mockito.when(option.getDialogue()).thenReturn(nextDialogue);

        Mockito.when(model.getOption(1)).thenReturn(option);

        controller.update(gui);

        Mockito.verify(model).getOption(1);
        Mockito.verify(model).setCurrentDialogue(nextDialogue);
    }

    @Test
    public void selectOptionTwo() throws IOException {
        // State: Showing options
        Mockito.when(model.isShowingOptions()).thenReturn(true);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.RIGHT);

        // Mock the option
        DialogueOption option = Mockito.mock(DialogueOption.class);
        Dialogue nextDialogue = Mockito.mock(Dialogue.class);
        Mockito.when(option.getDialogue()).thenReturn(nextDialogue);

        Mockito.when(model.getOption(2)).thenReturn(option);

        controller.update(gui);

        Mockito.verify(model).getOption(2);
        Mockito.verify(model).setCurrentDialogue(nextDialogue);
    }

    @Test
    public void givesReward() throws IOException {
        Mockito.when(model.isShowingOptions()).thenReturn(true);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        DialogueOption option = Mockito.mock(DialogueOption.class);
        Item reward = Mockito.mock(Item.class);
        Mockito.when(option.getReward()).thenReturn(reward);

        Mockito.when(model.getOption(0)).thenReturn(option);

        controller.update(gui);

        // Verify hero got the item
        Mockito.verify(hero, Mockito.times(1)).addToInventory(reward);
    }

    @Test
    public void doesNothingIfOptionIsNull() throws IOException {
        Mockito.when(model.isShowingOptions()).thenReturn(true);
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        Mockito.when(model.getOption(0)).thenReturn(null);

        controller.update(gui);

        // Should not crash, should not change dialogue
        Mockito.verify(model, Mockito.never()).setCurrentDialogue(Mockito.any());
        Mockito.verify(hero, Mockito.never()).addToInventory(Mockito.any());
    }

    @Test
    public void forceFinishesOnQuit() throws IOException {
        Mockito.when(gui.getNextAction()).thenReturn(GUI.ACTION.QUIT);

        controller.update(gui);

        Mockito.verify(model, Mockito.times(1)).forceFinish();
    }
}
