package com.project.asprela.model.entities;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DialogueOptionTest {
    @Test
    public void dialogueNoReward() {
        Dialogue nextDialogue = Mockito.mock(Dialogue.class);
        DialogueOption option = new DialogueOption("Take it",  nextDialogue);

        assertSame(nextDialogue, option.getDialogue());
        assertEquals("Take it", option.getText());
        assertNull(option.getReward());
    }

    @Test
    public void dialogueWithReward() {
        Dialogue nextDialogue = Mockito.mock(Dialogue.class);
        Item reward = Mockito.mock(Item.class);

        DialogueOption option = new DialogueOption("Take sword",  nextDialogue, reward);

        assertSame(nextDialogue, option.getDialogue());
        assertEquals("Take sword", option.getText());
        assertSame(reward, option.getReward());
    }
}
