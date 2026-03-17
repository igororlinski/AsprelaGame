## LDTS_0308 – Asprela

Asprela is a classic RPG game inspired by titles such as the original Zelda and Fallout games. The player becomes a hero, who has just woken up from a deep slumber in the depths of a magical fantasy world. You don't remember anything and Asprela has changed a lot since the last time you were alive... Will you be able to find your place in this new, odd world?

In the game, the player will be able to:

- explore the world's environment by moving the hero with arrow keys,
- engage enemies in interesting fighting mechanics with different fighting styles, testing his dexterity,
- interact with NPCs, including branching dialogue options,
- collect items and use them through an inventory interface.

The project was developed for LDTS 2025/26 by:

- Igor Orliński (up202501718@up.pt),
- Aneta Warzelová (up202502191@up.pt)

### IMPLEMENTED FEATURES

- **Exploration and movement** - The hero can move around the map, which contains entites such as NPCs, enemies and items (and of course - walls). To control the hero's movement, we use the arrow keys.
- **Interacting with items** - The hero can interact with other entities by pressing the `E` key, which is indicated by a red exclamation mark, which appears when he comes close to them. For now only an interaction with items is implemented, which makes hero pick up the item and place it in his inventory.
- **Opening inventory** - We can open up hero's inventory by pressing `I`. This switches the game state to the inventory state. It lists all the items, which are owned by the hero.

  ![Monvement Screnshot One](readme_images/old_delivery_readme/hero_movement.png)  ![Movement Screenshot Two](readme_images/old_delivery_readme/hero_movement_two.png)

  Figure 1 - Movement screenshots

  ![Item Pickup Screnshot One](readme_images/old_delivery_readme/item_pickup.png)  ![Item Pickup Screenshot Two](readme_images/old_delivery_readme/item_pickup_two.png)

  Figure 2 - Item pickup screenshots

  ![Inventory Screnshot](readme_images/old_delivery_readme/inventory.png)

  Figure 3 - Inventory screenshots

### PLANNED FEATURES

- **Fighting with enemies** - The hero is going to be able to figh enemies with different fight styles, testing the players dexterity with key-pressing minigames.
- **Bigger exploration maps** - Maps are going to be more interesting and bigger, with more levels.
- **Dialogues** - The hero will be able to speak to NPCs, choosing between dialgoue options that affect the story and the gameplay.
- **Hero stats** - The hero will posses stats that affect the dialogues and fights.
- **Usable items** - Items will be usable and grant bonuses to hero stats or make their fights easier in different ways, as well as being required to progress through missions.
- **HP Bar** - An HP bar will be added to the game screen.
- **New tile types** - The map is going to be filled with new, special tile types.

  ![Map Mockup](readme_images/old_delivery_readme/map_mockup.jpg)  ![Dialogue Window Mockup](readme_images/old_delivery_readme/dialogue_window_mockup.jpg)

  Figure 4 - Mockup drawings

### DESIGN

------------------------------------------------

#### THE GAME HAS TO INCLUDE COMPLETETLY DIFFERENT SCREENS AND FUNCTIONALITIES BASED ON THE STAGE THE HERO IS IN (EXPLORATION, FIGHT, ETC.)

**Problem in Context**

When we started thinking about implementing more and more game features, most requiring different screens, we realised that the game loop would be filled with "if-elses" and quite cluttered. Also, if we place the logic behind switching between screens in one loop, that could also cause a lot of bugs, mistakes and unreadable code.

**The Pattern**

We have applied the **State** pattern, which is done with state classes, which implement the **GameState** interface. This allows us to isolate the logic behind game states, making everything clearer and easier to maintain. Switching between screens is also much more clear this way.

**Implementation**

The following UML diagram shows how the classes were implemented:

![img.png](readme_images/old_delivery_readme/uml.png)

Figure 5 - State pattern UML

The state classes can be found in the following files:

- [GameState](src/main/java/com/project/asprela/gameengine/GameState.java)
- [StateManager](src/main/java/com/project/asprela/gameengine/StateManager.java)
- [ExplorationState](src/main/java/com/project/asprela/gameengine/ExplorationState.java)
- [InventoryState](src/main/java/com/project/asprela/gameengine/InventoryState.java)
- [Game](src/main/java/com/project/asprela/Game.java)

**Consequences**

The use of the State Pattern results in the following benefits:
- Each state has its own class, which prevents overlapping of responsibilities.
- Each state can be tested more easily and independently.
- The structure becomes more modular, easier to understand and simpler to develop.

------------------------------------------------

#### TILES CREATION
**Problem in Context**

Since our game map can have many different tiles, each location on the map
would have to construct a `Tile` object, meaning repetitively calling constructors.

This approach made it difficult to extend with new tile types, and every piece of code needing a tile would
have to know about all the concrete implementations and logic.

**The Pattern**

We have applied the **Factory** pattern. It encapsulates the creation of `Tile` objects based on the characters.
This is ideal for us with multiple map tile types, allowing easy additions and changes to tile creation logic in a single place.

**Implementation**

`TileFactory` is the factory class with a static method, `createTile(char c)`, that creates the correct tile based on the character.

`Tile` is the interface, with concrete implementations such as `WallTile` and `FloorTile`.

`Map` is the client that calls `TileFactory.createTile()` to instantiate a tile.

![factoryUML.png](readme_images/old_delivery_readme/factoryUML.png)

Figure 6 - Factory pattern UML

The state classes can be found in the following files:

- [Tile](src/main/java/com/project/asprela/gameworld/tiles/Tile.java)
- [TileFactory](src/main/java/com/project/asprela/gameworld/tiles/TileFactory.java)
- [FloorTile](src/main/java/com/project/asprela/gameworld/tiles/FloorTile.java)
- [WallTile](src/main/java/com/project/asprela/gameworld/tiles/WallTile.java)
- [Map](src/main/java/com/project/asprela/gameworld/Map.java)

**Consequences**

The use of Factory pattern lists these benefits:
- Adding a new tile type only requires updating the factory.
- `Map` does not depend on concrete tile types, only on the abstract `Tile`.
- All tile instantiation logic is in one location (`TileFactory`), improving code extendability.

Comparison to alternative:
•	Factory Solution:
- Alternative: If the `Map` directly instantiated tiles, every place using a tile would need to know the creation logic.
- Factory pattern solution: Creation is consistent, maintainable, and testable.

#### KEY STROKES MAPPING
**Problem in Context**

Movement logic was embedded inline, making the input handling difficult to extend. Arrow keys movement commands used for moving the hero
were processed via conditional checks, leading to long and hard to extend code. Each new action required changes in multiple places.

**The Pattern**

We have applied the **Command** pattern. This creates a command object for every user action, encapsulating all logic
needed to execute that action. It was selected here to help with different inputs detection (movement, interaction).

**Implementation**
`Command` is the interface, it defines the `execute()` method for all commands. It's concrete implementation
is the `MoveCommand`, that implements the movement logic.

`InputHandler` Maps keyboard strokes to corresponding command objects.

![commandUML.png](readme_images/old_delivery_readme/commandUML.png)

Figure 7 - Command pattern UML

The state classes can be found in the following files:

- [Command](src/main/java/com/project/asprela/userinput/Command.java)
- [MoveCommand](src/main/java/com/project/asprela/userinput/MoveCommand.java)
- [ExplorationState](src/main/java/com/project/asprela/gameengine/ExplorationState.java)
- [InputHandler](src/main/java/com/project/asprela/userinput/InputHandler.java)

**Consequences**

The use of Command pattern brings the following benefits:
- Input handling and game logic are separated.
- Adding new actions means adding new Command classes, not changing core loops.
- Easier unit testing for each command.
- Commands can be reused

Comparison with alternatives:
- Alternative: Direct input handling – conditional code in state loops. Becomes large and hard to manage.
- Command Pattern: Centralizes keys strokes input mapping, simplifying the controller logic and better for future extensibility.

#### KNOWN CODE SMELLS

As our game is going to be quite complex, the code structure is constantly evolving. We realise that there are many things we should fix for the final version of the game, mainly places in the code, where we veer off the rules of the design patterns and single-responsibility rule of SOLID. Main code smells that we identified are:

- Too many responsibilities are placed upon "State" classes, like GameState, InventoryState, StateManager. They are quite long and complex, even close to "god objects" and preferably should be split among a bigger number of classes.
- UI should be more separated from the game logic.
- MoveCommand has insight into the game mechanics (checks map walls and entities), but it should be isolated from those.
- Entities should actually be created by EntityFactory, but for now we generate them in the ExplorationState.
- Inventory logic is tied to hero class, but it should be implemented seperately.

### TESTING

- Screenshot of coverage testing report done in IntelliJ IDEA.
  ![Test coverage report screenshot](readme_images/old_delivery_readme/test_coverage.png)

- Screenshot of tests overview.
  ![Passed tests screenshot](readme_images/old_delivery_readme/tests_pass.png)
