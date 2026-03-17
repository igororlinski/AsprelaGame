package com.project.asprela.model.combat;

import com.project.asprela.model.entities.Enemy;
import com.project.asprela.model.entities.EntityColor;
import com.project.asprela.model.entities.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CombatTest {

    private Hero hero;
    private Enemy enemy;
    private Combat combat;

    // Setup for the tests
    @BeforeEach
    void setup() {
        hero = new Hero(0, 0, 'H', EntityColor.GREEN);
        enemy = new Enemy(0, 0, 'E', EntityColor.RED, 1);
        combat = new Combat(hero, enemy);
    }

    // Checking if starting rounds works correctly
    @Test
    void testStartRoundSetsPhaseAndTime() {
        combat.startRound('a', 3);
        assertEquals(CombatPhase.MASHING, combat.getPhase());
        assertEquals(0, combat.getPressCount());
        assertEquals(3, combat.getRequiredPresses());
    }

    // Checking if critical hits work
    @Test
    void testRegisterPressAndCriticalHit() {
        combat.startRound('a', 2);
        combat.registerPress('a');
        combat.registerPress('a');
        combat.registerPress('a');
        combat.registerPress('a');

        assertTrue(combat.isCriticalHit());
        assertEquals(4, combat.getPressCount());
    }

    // Testing chained attacks
    @Test
    void testApplyPlayerAttackNormalAndCritical() {
        combat.startRound('a', 1);
        combat.registerPress('a');
        combat.applyPlayerAttack();
        int healthAfterNormal = enemy.getHealth();
        assertTrue(healthAfterNormal < enemy.getMaxHealth());
        assertEquals(CombatPhase.PLAYER_RESULT, combat.getPhase());

        enemy = new Enemy(0,0,'E',null,1);
        combat = new Combat(hero, enemy);
        combat.startRound('a', 1);
        combat.registerPress('a');
        combat.registerPress('a');
        combat.applyPlayerAttack();
        assertTrue(combat.isCriticalHit());
    }

    // Checking if pressing wrong buttons does anything
    @Test
    void testRegisterPressWrongKeyDoesNothing() {
        combat.startRound('a', 2);
        combat.registerPress('b');
        combat.registerPress('c');
        combat.registerPress('d');
        combat.registerPress('k');
        combat.registerPress('z');

        assertEquals(0, combat.getPressCount());
        assertFalse(combat.isCriticalHit());
    }

    // Checking if zero presses does anything
    @Test
    void testApplyPlayerAttackWithZeroPresses() {
        combat.startRound('a', 2);
        combat.applyPlayerAttack();

        assertEquals(enemy.getMaxHealth(), enemy.getHealth());
        assertEquals(CombatPhase.PLAYER_RESULT, combat.getPhase());
    }

    // Exact ammount of presses doesn't go into a loop and does not crit
    @Test
    void testExactRequiredPressesNotCritical() {
        combat.startRound('a', 2);
        combat.registerPress('a');
        combat.registerPress('a');

        combat.applyPlayerAttack();

        assertFalse(combat.isCriticalHit());
        assertTrue(combat.getLastDamageDealt() > 0);
    }

    // Testing if enemy attack applies correctly and only once
    @Test
    void testApplyEnemyAttack() {
        combat.applyEnemyAttack(2);
        assertEquals(hero.getMaxHealth() - 2, hero.getHealth());
        combat.applyEnemyAttack(3);
        assertEquals(hero.getMaxHealth() - 2, hero.getHealth());
    }

    // Attack doesn't "overkill"
    @Test
    void testEnemyAttackDoesNotApplyTwiceAcrossPhase() {
        int startingHealth = hero.getHealth();

        combat.applyEnemyAttack(2);
        combat.applyEnemyAttack(2);

        assertEquals(startingHealth - 2, hero.getHealth());
    }

    // Combat finishes after enemy's death
    @Test
    void testCombatFinishedWhenEnemyAlreadyDead() {
        enemy.takeDamage(enemy.getMaxHealth());

        combat.startRound('a', 1);
        combat.applyPlayerAttack();
        combat.nextPhase();

        assertEquals(CombatPhase.FINISHED, combat.getPhase());
    }

    // Remaining time doesn't go into negatives
    @Test
    void testRemainingTimeNeverNegative() {
        combat.startRound('a', 1);

        double time = combat.getRemainingTime();
        assertTrue(time >= 0);
    }


    // Test if next phase starts correctly after fight ends
    @Test
    void testNextPhaseTransitions() {
        combat.startRound('a',1);
        combat.applyPlayerAttack();
        combat.nextPhase();
        if (enemy.isAlive()) {
            assertEquals(CombatPhase.ENEMY_ATTACK, combat.getPhase());
        }
        combat.nextPhase();
        assertTrue(combat.getPhase() == CombatPhase.START || combat.getPhase() == CombatPhase.FINISHED);
    }

    // Checking if generating press ammount is in correct range
    @Test
    void testGenerateRequiredPressesRange() {
        for (int level = 1; level <= 5; level++) {
            int presses = combat.generateRequiredPresses(level);
            assertTrue(presses >= 2 * level && presses <= 4 * level);
        }
    }

    // Testing round transitions after enemy attack
    @Test
    void testEnemyAttackPhaseResetsEnemyAttackApplied() {
        combat.startRound('a',1);
        combat.applyPlayerAttack();
        combat.nextPhase();

        combat.applyEnemyAttack(1);
        combat.nextPhase();

        combat.startRound('a',1);
        combat.applyEnemyAttack(1);

        assertEquals(hero.getMaxHealth() - 2, hero.getHealth());
    }

    // Checking if damage is not negative
    @Test
    void testDamageNeverNegative() {
        combat.startRound('a', 1);
        combat.registerPress('a');
        combat.applyPlayerAttack();

        assertTrue(combat.getLastDamageDealt() >= 0);
        assertTrue(enemy.getHealth() <= enemy.getMaxHealth());
    }

    // Checking if damage can heal enemy
    @Test
    void testDamageNeverHealsEnemy() {
        int initialHealth = enemy.getHealth();

        combat.startRound('a', 1);
        combat.applyPlayerAttack();

        assertTrue(enemy.getHealth() <= initialHealth);
    }

    // Testing time generation
    @Test
    void testStartRoundGeneratesTimeInRange() {
        for (int i = 0; i < 100; i++) {
            combat.startRound('a', 1);
            double remaining = combat.getRemainingTime();
            int level = combat.getEnemy().getLevel();
            assertTrue(remaining >= 3.0, "Time should be at least 3.0");
            assertTrue(remaining <= 5.0 + level / 2.5, "Time should not exceed max");
        }
    }

    // Testing if phases finished when hero is killed
    @Test
    void testEnemyAttackTransitionsToFinishedIfHeroDead() {
        hero.takeDamage(hero.getHealth(), null);

        combat.startRound('a', 1);
        combat.applyPlayerAttack();
        combat.nextPhase();
        combat.applyEnemyAttack(1);
        combat.nextPhase();

        assertEquals(CombatPhase.FINISHED, combat.getPhase());
    }


}
