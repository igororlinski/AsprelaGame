package com.project.asprela.state;

import com.project.asprela.controller.exploration.ExplorationController;
import com.project.asprela.model.entities.*;
import com.project.asprela.states.*;
import com.project.asprela.ui.GUI;
import com.project.asprela.view.exploration.entities.ExplorationView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExplorationStateTest {

    @Mock
    private GUI gui;

    @Mock
    private ExplorationController controller;

    @Mock
    private ExplorationView view;

    @Mock
    private Exploration model;

    @Mock
    private Hero hero;

    private ExplorationState explorationState;
    private List<Entity> entities;

    @BeforeEach
    void setUp() {
        entities = new ArrayList<>();
        when(model.getEntities()).thenReturn(entities);
        when(model.getHero()).thenReturn(hero);

        explorationState = new ExplorationState(gui, model);

        try {
            var controllerField = ExplorationState.class.getDeclaredField("controller");
            controllerField.setAccessible(true);
            controllerField.set(explorationState, controller);

            var viewField = ExplorationState.class.getDeclaredField("view");
            viewField.setAccessible(true);
            viewField.set(explorationState, view);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Exploration Constructor initializes well
    @Test
    void constructor_ShouldInitializeCorrectly() {
        assertEquals(explorationState, explorationState.getNextState());
    }

    // Update handles exceptions
    @Test
    void update_ShouldHandleIOException() throws IOException {
        doThrow(new IOException("Test IO Exception")).when(controller).update(gui);

        explorationState.update();
        GameState nextState = explorationState.getNextState();

        assertNull(nextState);
    }

    @Test
    void update_WhenInvalidEntityTypeForInteraction_ShouldBeHandled() {
        Entity invalidEntity = mock(Entity.class);
        when(controller.shouldInteract()).thenReturn(InteractionResult.PICKED_UP);
        when(controller.getInteractedEntity()).thenReturn(invalidEntity);

        assertDoesNotThrow(() -> explorationState.update());
        verify(controller).resetInteractionResult();
        verify(hero, never()).addToInventory(any());
    }

    @Test
    void update_WhenNoSpecialConditions_ShouldStayInSameState() throws IOException {
        when(controller.shouldInteract()).thenReturn(InteractionResult.NONE);

        explorationState.update();
        GameState nextState = explorationState.getNextState();

        assertEquals(explorationState, nextState);
        verify(controller).update(gui);
    }

    @Test
    void render_ShouldCallViewDraw() throws IOException {
        explorationState.render();

        verify(view).draw(gui);
    }

    @Test
    void render_ShouldHandleIOException() throws IOException {
        doThrow(new IOException("Render error")).when(view).draw(gui);

        assertDoesNotThrow(() -> explorationState.render());
    }

    @Test
    void getNextState_Initially_ShouldReturnSelf() {
        assertEquals(explorationState, explorationState.getNextState());
    }

    @Test
    void update_WhenExitRequested_ShouldSetNextStateToNull() throws IOException {
        when(controller.isExitRequested()).thenReturn(true);
        when(controller.shouldInteract()).thenReturn(InteractionResult.NONE);

        explorationState.update();

        assertNull(explorationState.getNextState());
    }

    @Test
    void update_WhenOpenInventory_ShouldTransitionToInventoryState() throws IOException {
        when(controller.shouldOpenInventory()).thenReturn(true);
        when(controller.shouldInteract()).thenReturn(InteractionResult.NONE);
        when(controller.getModel()).thenReturn(model);
        when(model.getHero()).thenReturn(hero);

        explorationState.update();

        assertTrue(explorationState.getNextState() instanceof InventoryState);
        verify(controller).resetInventoryRequest();
    }

    @Test
    void update_WhenInteractCombat_ShouldTransitionToCombatState() throws IOException {
        Enemy enemy = mock(Enemy.class);
        when(controller.shouldInteract()).thenReturn(InteractionResult.COMBAT);
        when(controller.getInteractedEntity()).thenReturn(enemy);
        when(controller.getModel()).thenReturn(model);
        when(model.getHero()).thenReturn(hero);
        when(model.getEntities()).thenReturn(entities);

        explorationState.update();

        assertTrue(explorationState.getNextState() instanceof CombatState);
        verify(controller).resetInteractionResult();
    }

    @Test
    void update_WhenInteractDialogue_ShouldTransitionToDialogueState() throws IOException {
        NPC npc = mock(NPC.class);
        when(controller.shouldInteract()).thenReturn(InteractionResult.DIALOGUE);
        when(controller.getInteractedEntity()).thenReturn(npc);
        when(controller.getModel()).thenReturn(model);
        when(model.getHero()).thenReturn(hero);
        when(model.getEntities()).thenReturn(entities);

        explorationState.update();

        assertTrue(explorationState.getNextState() instanceof DialogueState);
        verify(controller).resetInteractionResult();
    }

    @Test
    void update_WhenInteractPickUp_ShouldAddItemToHeroInventory() throws IOException {
        Item item = mock(Item.class);
        entities.add(item);

        when(controller.shouldInteract()).thenReturn(InteractionResult.PICKED_UP);
        when(controller.getInteractedEntity()).thenReturn(item);
        when(controller.getModel()).thenReturn(model);
        when(model.getHero()).thenReturn(hero);
        when(model.getEntities()).thenReturn(entities);

        explorationState.update();

        verify(hero).addToInventory(item);
        verify(controller).resetInteractionResult();
    }

}