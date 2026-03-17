package com.project.asprela.model.entities_factory;

import com.project.asprela.model.entities.*;

public interface EntityFactory {
    Entity create(EntityType type, EntityData data);
}

