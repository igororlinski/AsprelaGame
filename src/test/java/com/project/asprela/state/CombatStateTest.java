package com.project.asprela.state;

import com.project.asprela.controller.combat.CombatController;
import com.project.asprela.model.combat.Combat;
import com.project.asprela.model.entities.Enemy;
import com.project.asprela.model.entities.Hero;
import com.project.asprela.model.entities.Entity;
import com.project.asprela.states.CombatState;
import com.project.asprela.states.GameState;
import com.project.asprela.ui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class CombatStateTest {

    private Hero hero;
    private Enemy enemy;
    private GUI gui;
    private List<Entity> entities;
    private GameState returnState;
    private CombatState combatState;

    @BeforeEach
    void setup() throws Exception {
        hero = new Hero(0,0,'H', null);
        enemy = new Enemy(0,0,'E', null,1);
        entities = new ArrayList<>();
        entities.add(hero);
        entities.add(enemy);
        gui = mock(GUI.class);
        returnState = mock(GameState.class);

        combatState = new CombatState(gui, hero, enemy, returnState, entities);
    }

    private void injectMockController(CombatState state, CombatController mockController) {
        try {
            Field controllerField = CombatState.class.getDeclaredField("controller");
            controllerField.setAccessible(true);
            controllerField.set(state, mockController);
        } catch (Exception e) {
            fail("Failed to inject mock controller: " + e.getMessage());
        }
    }

    // Combat switches through stages
    @Test
    void testEnterSetsNextState() {
        combatState.enter();
        assertEquals(combatState, combatState.getNextState());
    }

    // Combat calls render
    @Test
    void testRenderCallsView() {
        try {
            combatState.render();
        } catch (Exception e) {
            fail("Render threw an exception");
        }
    }

    // Render doesn't throw
    @Test
    void testRenderNeverThrows() {
        assertDoesNotThrow(() -> combatState.render());
    }

    // State doesn't change until combat finishes
    @Test
    void testUpdate_WhenCombatNotFinished_NextStateRemainsSame() throws IOException {
        combatState.enter();

        CombatController mockController = mock(CombatController.class);
        Combat mockCombat = mock(Combat.class);

        when(mockController.isCombatFinished()).thenReturn(false);
        when(mockController.getModel()).thenReturn(mockCombat);
        when(mockCombat.getEnemy()).thenReturn(enemy);
        when(mockController.getEntities()).thenReturn(entities);

        injectMockController(combatState, mockController);

        combatState.update();

        assertEquals(combatState, combatState.getNextState());
        verify(mockController).update(gui);
    }

    // Combat is won and enemy is correctly removed
    @Test
    void testUpdate_WhenCombatFinished_EnemyDead_RemovesEnemyFromEntities() throws IOException {
        CombatController mockController = mock(CombatController.class);
        Combat mockCombat = mock(Combat.class);

        when(mockController.isCombatFinished()).thenReturn(true);
        when(mockController.getModel()).thenReturn(mockCombat);
        when(mockCombat.getEnemy()).thenReturn(enemy);
        when(mockController.getEntities()).thenReturn(entities);

        enemy.takeDamage(100);

        injectMockController(combatState, mockController);

        combatState.update();

        assertEquals(returnState, combatState.getNextState());
        assertFalse(entities.contains(enemy), "Enemy should be removed from entities when dead");
        verify(mockController).update(gui);
    }

    // Combat is lost and enemy not removed
    @Test
    void testUpdate_WhenCombatFinished_EnemyAlive_DoesNotRemoveEnemy() throws IOException {
        Enemy aliveEnemy = new Enemy(0,0,'E', null,1);
        List<Entity> freshEntities = new ArrayList<>();
        freshEntities.add(hero);
        freshEntities.add(aliveEnemy);

        CombatState freshState = new CombatState(gui, hero, aliveEnemy, returnState, freshEntities);

        CombatController mockController = mock(CombatController.class);
        Combat mockCombat = mock(Combat.class);

        when(mockController.isCombatFinished()).thenReturn(true);
        when(mockController.getModel()).thenReturn(mockCombat);
        when(mockCombat.getEnemy()).thenReturn(aliveEnemy);
        when(mockController.getEntities()).thenReturn(freshEntities);

        injectMockController(freshState, mockController);

        freshState.update();

        assertEquals(returnState, freshState.getNextState());
        assertTrue(freshEntities.contains(aliveEnemy), "Enemy should remain in entities when alive");
        verify(mockController).update(gui);
    }

    // Exception closes the game correctly
    @Test
    void testUpdate_WhenIOExceptionThrown_SetsNextStateToNull() throws IOException {
        CombatController mockController = mock(CombatController.class);

        doThrow(new IOException("Test exception")).when(mockController).update(gui);

        injectMockController(combatState, mockController);

        combatState.update();

        assertNull(combatState.getNextState(), "Next state should be null when IOException occurs");
    }

}
