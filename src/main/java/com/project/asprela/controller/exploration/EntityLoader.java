package com.project.asprela.controller.exploration;

import com.project.asprela.model.entities.Entity;
import com.project.asprela.model.entities.EntityColor;
import com.project.asprela.model.entities.EntityData;
import com.project.asprela.model.entities.EntityType;

import com.project.asprela.model.entities.*;
import com.project.asprela.model.entities_factory.EntityFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EntityLoader {

    private final EntityFactory factory;

    public EntityLoader(EntityFactory factory) {
        this.factory = factory;
    }

    public List<Entity> load() throws IOException {
        List<Entity> entities = new ArrayList<>();
        InputStream is = EntityLoader.class.getResourceAsStream("/Entities/Entities.txt");

        if (is == null)
            throw new IOException("Entities file not found");

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("\\s+");

                EntityType type = EntityType.valueOf(parts[0]);
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                char symbol = parts[3].charAt(0);
                EntityColor color = EntityColor.valueOf(parts[4]);

                // NPC data
                String name = null;
                List<String> dialogueLines = null;
                Dialogue complexDialogue = null;

                if(parts.length > 5) {
                    name = parts[5].replace("_", " "); // replace underscore with space for names
                    // is NPC and has dialogue
                    if (type == EntityType.NPC && parts.length > 6) {
                        String rawDialogue = String.join(" ", Arrays.copyOfRange(parts, 6, parts.length));
                        if (rawDialogue.startsWith("@")) {
                            complexDialogue = loadScenario(rawDialogue);
                        } else {
                            // Standard parsing for simple NPCs
                            rawDialogue = rawDialogue.replace("_", " ");
                            dialogueLines = Arrays.asList(rawDialogue.split("\\|"));
                        }
                    }
                }

                int level = 0;
                if (type == EntityType.ENEMY && parts.length > 5) {
                    level = Integer.parseInt(parts[5]);
                }

//                EntityData data = new EntityData(type, x, y, symbol, name, color, level, dialogueLines);
//                entities.add(factory.create(type, data));
                if (complexDialogue != null) {
                    NPC npc = new NPC(x, y, symbol, color, name, complexDialogue);
                    entities.add(npc);
                } else {
                    // Standard path
                    EntityData data = new EntityData(type, x, y, symbol, name, color, level, dialogueLines);
                    entities.add(factory.create(type, data));
                }
            }
        }

        return entities;
    }

    private Dialogue loadScenario(String scenarioId) {
        switch (scenarioId) {
            case "@WIZARD_GIFT_SCENARIO":
                Dialogue outcomeSword = new Dialogue(List.of("Excellent choice! Sharp and deadly."));
                Dialogue outcomePotion = new Dialogue(List.of("A wise choice. Stay healthy!"));

                EntityData swordData = new EntityData(
                        EntityType.ITEM, 0, 0, '/', "Steel Sword", EntityColor.CYAN, 0, null
                );
                EntityData potionData = new EntityData(
                        EntityType.ITEM, 0, 0, '&', "Health Potion", EntityColor.RED, 0, null
                );

                Item sword = (Item) factory.create(EntityType.ITEM, swordData);
                Item potion = (Item) factory.create(EntityType.ITEM, potionData);

                List<DialogueOption> options = List.of(
                        new DialogueOption("I want the Sword.", outcomeSword, sword),
                        new DialogueOption("I want the Potion.", outcomePotion, potion)
                );

                return new Dialogue(
                        List.of("Hello Hero!", "I have a gift for you.", "Which one do you desire?"),
                        options
                );

            case "@MYSTERY_CHEST":
                Dialogue outcomeRed = new Dialogue(List.of("The lid pops open... shiny!", "You found a Golden Apple!"));
                Dialogue outcomeBlue = new Dialogue(List.of("A cloud of dust coughs out...", "It's just a lump of coal."));
                Dialogue outcomeLeave = new Dialogue(List.of("Better safe than sorry.", "You step away from the chest."));

                EntityData appleData = new EntityData(
                        EntityType.ITEM, 0, 0, '@', "Golden Apple", EntityColor.YELLOW, 0, null
                );
                EntityData coalData = new EntityData(
                        EntityType.ITEM, 0, 0, '$', "Lump of Coal", EntityColor.BLACK_BRIGHT, 0, null
                );

                Item apple = (Item) factory.create(EntityType.ITEM, appleData);
                Item coal = (Item) factory.create(EntityType.ITEM, coalData);

                List<DialogueOption> optionsChest = List.of(
                        new DialogueOption("Press the RED button.", outcomeRed, apple),
                        new DialogueOption("Press the BLUE button.", outcomeBlue, coal),
                        new DialogueOption("Walk away.", outcomeLeave)
                );

                return new Dialogue(
                        List.of("You see a mechanical chest with two buttons.", "Which one do you press?"),
                        optionsChest
                );
            default:
                return new Dialogue(List.of("I have nothing to say."));
        }
    }


}
