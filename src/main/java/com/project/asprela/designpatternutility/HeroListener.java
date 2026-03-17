package com.project.asprela.designpatternutility;

import com.project.asprela.model.entities.HealthChangeCause;

public interface HeroListener {
    void onHealthChanged(int newHealth, int maxHealth, HealthChangeCause cause);
    void onHeroDeath();
}
