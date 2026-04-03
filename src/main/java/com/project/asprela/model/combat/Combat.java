package com.project.asprela.model.combat;

import com.project.asprela.model.entities.Enemy;
import com.project.asprela.model.entities.HealthChangeCause;
import com.project.asprela.model.entities.Hero;

import java.util.Random;

public class Combat {
    private final Hero hero;
    private final Enemy enemy;
    private CombatPhase phase = CombatPhase.START;

    private char targetKey;
    private int pressCount;
    private int requiredPresses;
    private long endTimeMillis;
    private boolean criticalHit;
    private int lastDamageDealt = 0;
    private boolean enemyAttackApplied = false;
    private boolean playerSucceededLastRound = false;
    private final Random random = new Random();

    public Combat(Hero hero, Enemy enemy) {
        this.hero = hero;
        this.enemy = enemy;
    }

    public void startRound(char targetKey, int requiredPresses) {
        this.targetKey = targetKey;
        this.requiredPresses = requiredPresses;
        this.pressCount = 0;
        this.criticalHit = false;
        double duration = generateTime(getEnemy().getLevel());
        this.endTimeMillis = System.currentTimeMillis() + (long)(duration * 1000);
        this.phase = CombatPhase.MASHING;
    }

    public void registerPress(char input) {
        if (input == targetKey)
            pressCount++;
        if (pressCount >= 2 * requiredPresses)
            criticalHit = true;
    }

    public void applyPlayerAttack() {
        if (lastDamageDealt > 0) return;

        playerSucceededLastRound = pressCount >= requiredPresses;

        int damage = 0;
        if (criticalHit)
            damage = hero.rollAttack() + hero.rollAttack();
        else if (pressCount >= requiredPresses)
            damage = hero.rollAttack();

        enemy.takeDamage(damage);
        lastDamageDealt = damage;

        phase = CombatPhase.PLAYER_RESULT;
    }

    public void applyEnemyAttack(int baseDamage) {
        if (!enemyAttackApplied) {
            if (!playerSucceededLastRound) {
                hero.takeDamage(baseDamage, HealthChangeCause.DAMAGE_ENEMY);
            }
            enemyAttackApplied = true;
        }
    }

    public void nextPhase() {
        switch (phase) {
            case PLAYER_RESULT -> {
                if (!enemy.isAlive()) {
                    phase = CombatPhase.FINISHED;
                } else if (isPlayerSucceededLastRound()) {
                    phase = CombatPhase.START;
                } else {
                    phase = CombatPhase.ENEMY_ATTACK;
                }
            }
            case ENEMY_ATTACK -> {
                phase = (hero.isAlive() && enemy.isAlive()) ? CombatPhase.START : CombatPhase.FINISHED;
                enemyAttackApplied = false;
                playerSucceededLastRound = false;
            }
            default -> {}
        }
        lastDamageDealt = 0;
    }

    public boolean isCombatFinished() {
        return phase == CombatPhase.FINISHED;
    }

    private double generateTime(int level) {
        return 3.0 + random.nextDouble() * (5.0 + level / 2.5 - 3.0);
    }

    public int generateRequiredPresses(int level) {
        int min = 2*level;
        int max = 4*level;
        return min + random.nextInt(max - min + 1);
    }

    public CombatPhase getPhase() { return phase; }
    public char getTargetKey() { return targetKey; }
    public int getPressCount() { return pressCount; }
    public int getRequiredPresses() { return requiredPresses; }
    public boolean isCriticalHit() { return criticalHit; }
    public int getLastDamageDealt() { return lastDamageDealt; }
    public Hero getHero() { return hero; }
    public Enemy getEnemy() { return enemy; }
    public double getRemainingTime() { return Math.max(0, (endTimeMillis - System.currentTimeMillis()) / 1000.0);}
    public boolean isPlayerSucceededLastRound() { return playerSucceededLastRound; }
}
