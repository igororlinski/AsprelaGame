package com.project.asprela.state;

import com.project.asprela.model.entities.Dialogue;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.model.entities.NPC;
import com.project.asprela.states.DialogueState;
import com.project.asprela.states.GameState;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DialogueStateTest {

    // Dialogue is kept until finished
    @Test
    void testDialogueStaysUntilFinished() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        NPC npc = mock(NPC.class);
        GameState previous = mock(GameState.class);

        DialogueState state = new DialogueState(gui, hero, npc, previous, List.of());

        state.enter();
        state.update();

        assertEquals(state, state.getNextState());
        verify(previous, never()).enter();
    }

    // State is kept correctly in dialogue
    @Test
    void testEnterResetsNextStateToSelf() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        NPC npc = mock(NPC.class);
        GameState previous = mock(GameState.class);

        DialogueState state = new DialogueState(gui, hero, npc, previous, List.of());

        state.enter();

        assertSame(state, state.getNextState());
    }

    // State is kept with rendering
    @Test
    void testRenderDoesNotChangeState() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        GameState previous = mock(GameState.class);

        Dialogue dialogue = mock(Dialogue.class);
        when(dialogue.getLength()).thenReturn(1);
        when(dialogue.getLine(0)).thenReturn("Hello");

        NPC npc = mock(NPC.class);
        when(npc.getDialogue()).thenReturn(dialogue);

        DialogueState state = new DialogueState(gui, hero, npc, previous, List.of());
        state.enter();

        state.render();

        assertSame(state, state.getNextState());
    }

    // Updating handles gui exceptions
    @Test
    void testUpdateHandlesGuiExceptions() throws Exception {
        GUI gui = mock(GUI.class);
        doThrow(new RuntimeException("boom")).when(gui).readNextChar();

        Hero hero = mock(Hero.class);
        NPC npc = mock(NPC.class);
        GameState previous = mock(GameState.class);

        DialogueState state = new DialogueState(gui, hero, npc, previous, List.of());
        state.enter();

        assertDoesNotThrow(state::update);
        assertSame(state, state.getNextState());
    }

    // Game cant end in dialogue
    @Test
    void testNextStateNeverNullDuringDialogue() {
        GUI gui = mock(GUI.class);
        Hero hero = mock(Hero.class);
        NPC npc = mock(NPC.class);
        GameState previous = mock(GameState.class);

        DialogueState state = new DialogueState(gui, hero, npc, previous, List.of());
        state.enter();
        state.update();

        assertNotNull(state.getNextState());
    }

}

