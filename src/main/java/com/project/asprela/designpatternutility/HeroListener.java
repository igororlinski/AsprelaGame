    package com.project.asprela.designpatternutility;

    import com.project.asprela.model.entities.HealthChangeCause;
    import com.project.asprela.model.entities.InventoryChange;
    import com.project.asprela.model.entities.Item;

    public interface HeroListener {
        default void onHealthChanged(int newHealth, int maxHealth, HealthChangeCause cause) {}
        default void onHeroDeath() {}
        default void onItemChange(Item item, InventoryChange change) {}
    }
