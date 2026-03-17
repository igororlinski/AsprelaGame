package com.project.asprela.model.dialogue;

import com.project.asprela.model.entities.Dialogue;
import com.project.asprela.model.entities.DialogueOption;
import com.project.asprela.model.entities.NPC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DialogueModelTest {
    private DialogueModel model;
    private Dialogue dialogueOpt;
    private Dialogue dialogueSimple;
    private NPC mockNPC;

    @BeforeEach
    public void setUp() {
        mockNPC = Mockito.mock(NPC.class);

        dialogueSimple = new Dialogue(List.of("Hello.", "Look around."));
        DialogueOption option1 = new DialogueOption("Apple", dialogueSimple);
        DialogueOption option2 = new DialogueOption("Banana", dialogueSimple);
        dialogueOpt = new Dialogue(List.of("Which do you prefer?"), List.of(option1, option2));

        when(mockNPC.getDialogue()).thenReturn(dialogueSimple);
        when(mockNPC.getName()).thenReturn("Villager");

        model = new DialogueModel(mockNPC);
    }

    @Test
    public void initializationIsCorrect() {
        assertEquals("Villager", model.getSpeakerName());
        assertEquals("Hello.", model.getCurrentText());
        assertFalse(model.isFinished());
        assertFalse(model.isShowingOptions());
    }

    @Test
    public void advanceText() {
        assertEquals("Hello.", model.getCurrentText());

        model.nextLine();
        assertEquals("Look around.", model.getCurrentText());
    }

    @Test
    public void linearDialogueFinish() {
        model.nextLine();
        model.nextLine();

        assertTrue(model.isFinished());
    }

    @Test
    public void dialogueWithOptionsFinish() {
        when(mockNPC.getDialogue()).thenReturn(dialogueOpt);
        model = new DialogueModel(mockNPC);

        assertEquals("Which do you prefer?", model.getCurrentText());

        model.nextLine();

        assertFalse(model.isFinished());
        assertTrue(model.isShowingOptions());
        assertEquals("Choose wisely...", model.getCurrentText());
    }

    @Test
    public void nextLineBlockIfShowingOptions() {
        when(mockNPC.getDialogue()).thenReturn(dialogueOpt);
        model = new DialogueModel(mockNPC);
        model.nextLine();

        assertTrue(model.isShowingOptions());

        model.nextLine(); // return

        assertTrue(model.isShowingOptions());
        assertFalse(model.isFinished());
    }

    @Test
    public void getOptionReturnsCorrectOptionOnlyWhenShowing() {
        when(mockNPC.getDialogue()).thenReturn(dialogueOpt);
        model = new DialogueModel(mockNPC);

        assertNull(model.getOption(0));

        model.nextLine();

        assertNotNull(model.getOption(0));
        assertEquals("Apple", model.getOption(0).getText());
        assertEquals("Banana", model.getOption(1).getText());
    }

    @Test
    public void getOptionReturnsNullForInvalidIndex() {
        when(mockNPC.getDialogue()).thenReturn(dialogueOpt);
        model = new DialogueModel(mockNPC);
        model.nextLine(); // Showing options

        assertNull(model.getOption(5)); // Out of bounds
        assertNull(model.getOption(-1));
    }

    @Test
    public void setCurrentDialogueResetsState() {
        model.nextLine();

        // Switch dialogue manually
        model.setCurrentDialogue(dialogueOpt);

        // Should be at start of NEW dialogue
        assertEquals("Which do you prefer?", model.getCurrentText());
        assertFalse(model.isFinished());
    }

    @Test
    public void forceFinish() {
        assertFalse(model.isFinished());

        model.forceFinish();

        assertTrue(model.isFinished());
    }
}
