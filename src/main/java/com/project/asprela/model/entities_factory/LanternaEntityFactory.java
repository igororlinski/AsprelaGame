package com.project.asprela.model.entities_factory;

import java.util.List;
import com.project.asprela.model.entities.*;

public class LanternaEntityFactory  implements EntityFactory {
    @Override
    public Entity create(EntityType type, EntityData data) {
        return switch (type) {
            case HERO -> new Hero(
                    data.x(),
                    data.y(),
                    data.symbol(),
                    data.color()
            );

            case ENEMY -> new Enemy(
                    data.x(),
                    data.y(),
                    data.symbol(),
                    data.color(),
                    data.level()
            );

            case NPC -> {
                // potential null dialogue
                List<String> lines = data.dialogueLines() != null ? data.dialogueLines() : List.of("...");

                Dialogue dialogue = new Dialogue(lines);

                String npcName = data.name() != null ? data.name() : "Villager";

                yield new NPC(
                        data.x(),
                        data.y(),
                        data.symbol(),
                        data.color(),
                        npcName,
                        dialogue
                );
            }

            case ITEM -> new Item(
                    data.x(),
                    data.y(),
                    data.symbol(),
                    data.name(),
                    data.color()
            );
        };
    }
}
