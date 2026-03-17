package com.project.asprela.model.combat;

import java.util.Random;

public enum DamageDice {
    D2(2),
    D3(3),
    D4(4),
    D6(6),
    D8(8),
    D10(10),
    D12(12),
    D20(20);

    private final int max;
    private static final Random random = new Random();

    DamageDice(int max) {
        this.max = max;
    }

    public int roll() {
        return random.nextInt(max) + 1;
    }

    public DamageDice upgrade() {
        int nextOrdinal = Math.min(this.ordinal() + 1, DamageDice.values().length - 1);
        return DamageDice.values()[nextOrdinal];
    }
}
