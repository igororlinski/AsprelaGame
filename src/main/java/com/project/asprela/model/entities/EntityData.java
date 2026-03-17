package com.project.asprela.model.entities;

import java.util.List;

public record EntityData(
        EntityType type,
        int x,
        int y,
        char symbol,
        String name,
        EntityColor color,
        int level,
        List<String> dialogueLines
) {}
