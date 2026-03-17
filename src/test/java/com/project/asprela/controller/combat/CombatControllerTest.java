    package com.project.asprela.controller.combat;

    import com.project.asprela.model.combat.Combat;
    import com.project.asprela.model.combat.CombatPhase;
    import com.project.asprela.model.entities.Enemy;
    import com.project.asprela.model.entities.Hero;
    import com.project.asprela.model.entities.Entity;
    import com.project.asprela.ui.GUI;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;

    import java.io.IOException;
    import java.util.ArrayList;
    import java.util.List;

    import static org.mockito.Mockito.*;
    import static org.junit.jupiter.api.Assertions.*;

    class CombatControllerTest {

        private Hero hero;
        private Enemy enemy;
        private Combat combat;
        private CombatController controller;
        private List<Entity> entities;
        private GUI gui;

        @BeforeEach
        void setup() {
            hero = new Hero(0,0,'H', null);
            enemy = new Enemy(0,0,'E', null,1);
            entities = new ArrayList<>();
            entities.add(hero);
            entities.add(enemy);
            combat = new Combat(hero, enemy);
            controller = new CombatController(combat, entities);
            gui = mock(GUI.class);
        }

        // Test of normal attack working
        @Test
        void testUpdateMashingNormalHit() throws IOException {
            combat.startRound('a',2);
            when(gui.readNextChar()).thenReturn("a");
            controller.update(gui);
            assertEquals(CombatPhase.MASHING, combat.getPhase());
        }

        // Updating phases after showing results
        @Test
        void testUpdatePlayerResultNextPhase() throws IOException {
            combat.startRound('a',1);
            combat.registerPress('a');
            combat.applyPlayerAttack();
            when(gui.getNextAction()).thenReturn(GUI.ACTION.SELECT);
            controller.update(gui);
            assertEquals(CombatPhase.ENEMY_ATTACK, combat.getPhase());
        }

        // Enemy gets to go after player confirms
        @Test
        void testUpdateEnemyAttackNextPhase() throws IOException {
            combat.startRound('a',1);
            combat.registerPress('a');
            combat.applyPlayerAttack();
            combat.nextPhase();
            when(gui.getNextAction()).thenReturn(GUI.ACTION.SELECT);
            controller.update(gui);
            assertEquals(CombatPhase.START, combat.getPhase());
        }

        // Begins with mashing
        @Test
        void testStartPhaseTransitionsToMashing() throws IOException {
            controller.update(gui);

            assertEquals(CombatPhase.MASHING, combat.getPhase());
        }

        // Chceks if attack's applied after enough presses
        @Test
        void testMashingTriggersImmediateAttackWhenCritical() throws IOException {
            combat.startRound('a', 1);
            when(gui.readNextChar()).thenReturn("a");

            controller.update(gui);
            controller.update(gui);

            assertEquals(CombatPhase.PLAYER_RESULT, combat.getPhase());
        }

        // Without select the game doesn't move on
        @Test
        void testPlayerResultWithoutSelectDoesNotAdvance() throws IOException {
            combat.startRound('a', 1);
            combat.registerPress('a');
            combat.applyPlayerAttack();

            when(gui.getNextAction()).thenReturn(null);

            controller.update(gui);

            assertEquals(CombatPhase.PLAYER_RESULT, combat.getPhase());
        }

        // Enemy attacks vbefore input
        @Test
        void testEnemyAttackAppliesDamageBeforeSelect() throws IOException {
            combat.startRound('a', 1);
            combat.registerPress('a');
            combat.applyPlayerAttack();
            combat.nextPhase();

            int healthBefore = hero.getHealth();
            controller.update(gui);

            assertEquals(healthBefore - 1, hero.getHealth());
        }

        // If the round starts properly
        @Test
        void testStartRoundInitializesTargetKeyAndRequiredPresses() throws IOException {
            controller.update(gui);

            char key = combat.getTargetKey();
            int required = combat.getRequiredPresses();

            assertTrue(key >= 'a' && key <= 'z');
            assertTrue(required >= 2 && required <= 4);
        }

        // Mashing ignores wrong keys
        @Test
        void testMashingIgnoresWrongKeys() throws IOException {
            combat.startRound('a', 2);
            when(gui.readNextChar()).thenReturn("b");
            controller.update(gui);

            assertEquals(0, combat.getPressCount());
        }

    }
