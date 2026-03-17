package com.project.asprela.model.entities;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DialogueTest {
    @Test
    public void dialogueLinesNoOptions() {
        List<String> lines = List.of("Hello, traveller", "It looks scary to walk alone.");
        Dialogue dialogue = new Dialogue(lines);

        assertEquals(2, dialogue.getLength());
        assertEquals("Hello, traveller", dialogue.getLine(0));
        assertEquals("It looks scary to walk alone.", dialogue.getLine(1));

        // Verify options list is empty (not null)
        assertNotNull(dialogue.getOptions());
        assertTrue(dialogue.getOptions().isEmpty());
        assertFalse(dialogue.hasOptions());
    }

    @Test
    public void dialogueLinesWithOptions() {
        List<String> lines = List.of("Choose wisely..");
        DialogueOption option1 = Mockito.mock(DialogueOption.class);
        DialogueOption option2 = Mockito.mock(DialogueOption.class);

        Dialogue dialogue = new Dialogue(lines, List.of(option1, option2));

        assertTrue(dialogue.hasOptions());
        assertEquals(2, dialogue.getOptions().size());
        assertEquals(option1, dialogue.getOptions().get(0));
        assertEquals(option2, dialogue.getOptions().get(1));
    }

    @Test
    public void getLengthReturnsCorrectSize() {
        Dialogue d1 = new Dialogue(List.of("A"));
        Dialogue d2 = new Dialogue(List.of("A", "B", "C"));
        Dialogue dEmpty = new Dialogue(List.of());

        assertEquals(1, d1.getLength());
        assertEquals(3, d2.getLength());
        assertEquals(0, dEmpty.getLength());
    }

    @Test
    public void getLineOutOfBounds() {
        Dialogue dialogue = new Dialogue(List.of("One line only"));

        assertEquals("", dialogue.getLine(-1));
        assertEquals("", dialogue.getLine(100));
        assertEquals("One line only", dialogue.getLine(0));
    }
}
