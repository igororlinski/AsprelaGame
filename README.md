## LDTS_0308 – "Asprela"

Asprela is a classic RPG game inspired by titles such as the original Zelda and Fallout games. The player becomes a hero, who has just woken up from a deep slumber in the depths of a magical fantasy world. You don't remember anything and Asprela has changed a lot since the last time you were alive... Will you be able to find your place in this new, odd world?

**The game's main mechanics are:**
- exploring the world's environment by moving the hero with arrow keys,
- engaging enemies in dexterity-testing fighting mechanics,
- talking to NPCs with branching dialogue options,
- collecting items scattered throughout the world.

**The project was developed for LDTS 2025/26 by:**
- Igor Orliński (up202501718@up.pt),
- Aneta Warzelová (up202502191@up.pt)

### IMPLEMENTED FEATURES

- **Exploration and movement** - The hero can move around the map, which contains entities such as NPCs, enemies and items. To control the hero's movement, the player uses the arrow keys.
- **Interaction with entities** - The hero can interact with entities next to them, by pressing the `E` key, which is indicated by a red exclamation mark (the exclamation mark appears when hero comes close to the entity).
- **Picking up items** - Items are represented on the map as different special characters. Interacting with an item makes the hero pick it up. It then appears in his inventory, with a unique name and colour.
- **Opening inventory** - We can open up hero's inventory by pressing `I`. This switches the game state to the inventory state. It lists all the items, which are owned by the hero. The player can return to the game state by pressing ESC.
- **Interacting with enemies** - Enemies are represented on the map as different non-latin letters. A hero can interact with an enemy, engaging him in a fight. Defeating an enemy removes him from the map, possibly unlocking a passage to a further part of it.
- **Combat** - Actual combat with the enemy is based on player's dexterity. Every round a random letter appears on the screen, with a goal number of presses, as well as a timer. The player has to press that button as many times as possible in the given time. If they reach the goal number, at the end of the round they deal damage to the enemy. If they reach double the number, they deal double damage. If they don't reach the number, they fail to deal damage to the enemy. Every round of combat the player loses one health point. The fight goes on until either the enemy or the player is defeated. The number of required presses and the given time are random within a certain threshold, which is determined by the enemy's level. 
- **Speaking to NPCs** - NPCs are represented on the map as different letters from the latin alphabet. The hero can interact with them, entering a dialogue state. They can choose between different dialogue options with the given keys. Their choices can have consequences, for example they might be rewarded a different item at the end of the dialogue, depending on the dialogue they chose.
- **HP bar** - An HP bar is displayed in the top right corner of the screen during most of the states. It shows the hero's remaining hearts. If the hero is damaged, a heart disappears and the rest of the hearts flicker with a colour dependent on the damage type received.
- **Hero stats** - The hero has different stats like the HP or the damage dice, which influence his combat.
- **Spike tiles** - On the map the hero can stumble upon spike tiles, which activate and deactivate in a certain rhythm. The player needs to go through them as fast as possible, when they are deactivated. If they get caught on the spike tile, when it activates, they get stopped and dealt one heart of damage.


![Map screenshot 1](readme_images/final_delivery_readme/map1.png)  ![Map screenshot 2](readme_images/final_delivery_readme/map2.png)
  
Figure 1 - Screenshots of fragments of the map

![Inventory screenshot 1](readme_images/final_delivery_readme/inventory1.png)  ![Inventory screenshot 2](readme_images/final_delivery_readme/inventory2.png) ![Inventory screenshot 3](readme_images/final_delivery_readme/inventory3.png)
  
Figure 2 - Item pickup and inventory screenshots

![Combat screenshot 1](readme_images/final_delivery_readme/combat1.png)   ![Combat screenshot 2](readme_images/final_delivery_readme/combat2.png)   ![Combat screenshot 3](readme_images/final_delivery_readme/combat3.png)
  
Figure 3 - Combat screenshots

![Dialogue screenshot 1](readme_images/final_delivery_readme/dialogue1.png) ![Dialogue screenshot 2](readme_images/final_delivery_readme/dialogue2.png)
  
Figure 4 - Dialogue screenshots

![Spikes screenshot](readme_images/final_delivery_readme/spikes.png)
  
Figure 5 - Spikes screenshot
  
#### PLANNED FEATURES WE DIDN'T MANAGE TO IMPLEMENT

There are two things from the initial plan that we didn't have time to implement. They would be the next steps, if we continued development.

- **More map levels** - There would be more levels to the game, with different game maps.
- **Usable items** - Items would be usable, affecting hero's statistics, as well as outcomes of fights and dialogues.

### DESIGN

In our game we use the MVC architecture, taking use of some design patterns. We list the five important design patterns below.

#### DIFFERENT GAME STATES

**Problem in Context**

When we started thinking about implementing more and more game features, most requiring different screens, we realised that the game loop would be filled with "if-elses" and quite cluttered. Also, if we place the logic behind switching between screens in one loop, that could also cause a lot of bugs, mistakes and unreadable code.

**The Pattern**

We have applied the **State** pattern, which is done with state classes, which implement the **GameState** interface. This allows us to isolate the logic behind game states, making everything clearer and easier to maintain. Switching between screens is also much more clear this way.

**Implementation**

The following UML diagram shows how the classes were implemented:

![img.png](readme_images/final_delivery_readme/StatePatternUML.png)

Figure 6 - State pattern UML

The state pattern elements can be found in the following files:

- [ExplorationState](src/main/java/com/project/asprela/states/ExplorationState.java)
- [InventoryState](src/main/java/com/project/asprela/states/InventoryState.java)
- [DialogueState](src/main/java/com/project/asprela/states/DialogueState.java)
- [CombatState](src/main/java/com/project/asprela/states/CombatState.java)
- [GameState](src/main/java/com/project/asprela/states/GameState.java)
- [StateManager](src/main/java/com/project/asprela/states/StateManager.java)
- [Game](src/main/java/com/project/asprela/gameloop/Game.java)

**Consequences**

The use of the State Pattern results in the following benefits:
- Each state has its own class, which prevents overlapping of responsibilities.
- Each state can be tested more easily and independently.
- The structure becomes more modular, easier to understand and simpler to develop.

------------------------------------------------

#### KEY STROKES MAPPING
**Problem in Context**

Movement logic was embedded inline, making the input handling difficult to extend. Arrow keys movement commands used for moving the hero
were processed via conditional checks, leading to long and hard to extend code. Each new action required changes in multiple places.

**The Pattern**

We have applied the **Command** pattern. This creates a command object for user movement actions, encapsulating all logic
needed to execute these actions. It was selected here to help with different inputs detection (movement, interaction).

**Implementation**
Command is the interface, it defines the execute() method for all commands. It's concrete implementation
is the MoveCommand, that implements the movement logic.

InputHandler Maps keyboard strokes to corresponding command objects.

![commandUML.png](readme_images/final_delivery_readme/CommandPatternUML.png)

Figure 7 - Command pattern UML

The command pattern elements can be found in the following files:

- [Command](src/main/java/com/project/asprela/userinput/Command.java)
- [InputHandler](src/main/java/com/project/asprela/userinput/InputHandler.java)
- [MoveCommand](src/main/java/com/project/asprela/userinput/MoveCommand.java)
- [ExplorationController](src/main/java/com/project/asprela/controller/exploration/ExplorationController.java)

**Consequences**

The use of Command pattern brings the following benefits:
- Input handling and game logic are separated.
- Adding new actions means adding new Command classes, not changing core loops.
- Easier unit testing for each command.
- Commands can be reused

------------------------------------------------

#### SEPARATE HEALTH BAR LOGIC

**Problem in Context**

The health bar in the corner of the screen should flash adn be updated when the hero is hurt, but that could happen in many different ways and in different states. 
It should also flash in different colours, depending on the damage type. As the health bar is a separate entity, existing outside of the states, we want to keep that logic separate.

**The Pattern**

We have applied the Observer pattern to separate the hero’s health logic from the states and game logic.
The hero notifies HP observers about health changes, which makes it react independently, updating its visuals.

**Implementation**

There is a HeroListener interface, implemented by the Hero. Everytime the hero gets hurt, the listener is notified with the cause of the damage and the Hero's updated health.
The view than updates the hearts and begins flashing them for some time, as well as changes their colour.

![ObserverUML.png](readme_images/final_delivery_readme/ObserverUML.png)

Figure 8 - Observer pattern UML

The observer pattern elements can be found in the following files:
- [HeroListner](src/main/java/com/project/asprela/designpatternutility/HeroListener.java)
- [Hero](src/main/java/com/project/asprela/model/entities/Hero.java)
- [HPView](src/main/java/com/project/asprela/view/exploration/effects_and_fragments/HPView.java)
- [HPState](src/main/java/com/project/asprela/view/exploration/effects_and_fragments/HPState.java)
- [HealthChangeCause](src/main/java/com/project/asprela/model/entities/HealthChangeCause.java)

**Consequences**

The use of Command pattern brings the following benefits:
- It is much easier to implement new damage types and effects and connect them to the health bar.
- Health bar is completely separate from the state / combat.
- The health bar works completely seamlessly and asynchronously to other game logic.

------------------------------------------------

#### CREATING ENTITIES FROM A FILE

**Problem in Context**

We store game entities in a separate file. To populate the map with them, we have to first load the file and create entities in the game.
Creating them directly while parsing the file would directly connect file loading logic with entity classes and make the classes difficult to extend.

**The Pattern**

We have applied the **Factory** pattern. An EntityFactory interface defines a common entity method, while the concrete Lanterna factory decides which specific entity class should be created. 
This makes the entity creation logic centralized and separate from file parsing.

**Implementation**

The EntityLoader is only responsible for parsing the data from the file.
Actual object creation is done in EntityFactory interface, implemented by LanternaEntityFactory. 

![FactoryUML.png](readme_images/final_delivery_readme/EntityFactoryUML.png)

Figure 9 - Factory pattern UML

The factory pattern elements can be found in the following files:
- [EntityFactory](src/main/java/com/project/asprela/model/entities_factory/EntityFactory.java)
- [LanternaEntityFactory](src/main/java/com/project/asprela/model/entities_factory/LanternaEntityFactory.java)
- [EntityData](src/main/java/com/project/asprela/model/entities/EntityData.java)
- [EntityLoader](src/main/java/com/project/asprela/controller/exploration/EntityLoader.java)
- [GameInitializer](src/main/java/com/project/asprela/gameloop/GameInitializer.java)
- [All entity models](src/main/java/com/project/asprela/model/entities)

**Consequences**

The use of Factory pattern has the following consequences:
- Entity creation is decoupled from file loading logic.
- Adding a new entity type requires changes only in the factory.
- The loader is simple and does only parsing.
- Entity creation is consistent and easy to maintain.

------------------------------------------------

#### RENDERING THE GUI THROUGH LANTERNA

**Problem in Context**

The game needs a common GUI for drawing entities and handling input, but the Lanterna library is very separate and has its own classes. 
If we used Lanterna directly in the classes, changing the rendering system to a different one would require rebuilding the whole game.

**The Pattern**

We have applied the **Adapter** pattern. The views are using a GUI interface, which is implemented by the LanternaRenderer. 
The LanternaRenderer adapts the Lanterna library to the GUI, allowing the game to call generic GUI methods without knowing anything about the library.

**Implementation**

GUI defines all drawing and input methods. LanternaRenderer implements GUI, translating calls to Lanterna.

![adapterUML.png](readme_images/final_delivery_readme/AdapterUML.png)

Figure 10 - Adapter pattern UML

The adapter pattern elements can be found in the following files:
- [GUI](src/main/java/com/project/asprela/ui/GUI.java)
- [LanternaRenderer](src/main/java/com/project/asprela/ui/LanternaRenderer.java)
- [All the view files](src/main/java/com/project/asprela/view)

**Consequences**

The use of Factory pattern has the following consequences:
- The view and game logic layers are completely separate from the rendering library.
- Replacing Lanterna or adding a new rendering backend requires only a new GUI implementation.
- Views are very simple.

### KNOWN CODE SMELLS

Although we think our games structure is clean, easy to maintain and expand - there are still some aspects of it, which would definitely need changes and "cleanup":
- Parts of the health bar logic are placed in the views, which probably should be moved to a new controller.
- Command pattern is implemented mostly for movement, other inputs should also be treated as commands for consistency.
- A design pattern (like factory) should probably be implemented for the map creation.
- LanternaRenderer should be split into smaller files, maybe one handling input and some others handling output, as it is a very big file right now.
- Some files might need to be sorted in another way, into other folders.

### TESTING
- Test Summary 100 % successful.
Link: [Test Summary](build/reports/tests/test/index.html)
  ![Test summary screenshot](readme_images/final_delivery_readme/test_summary.png)
Figure 11 - Test Summary


- Coverage testing report done in IntelliJ IDEA.
- The ui package, specifically the LanternaRenderer class, significantly impacts code coverage metrics because it acts as a direct wrapper around the external Lanterna library.
- We chose to leave out this class from unit testing.

Link: [Coverage Test Report](docs/coverage_report/index.html)
![Test coverage report screenshot](readme_images/final_delivery_readme/test_coverage.png)

Figure 12 - Test coverage report screenshot


- Pitest report
Link: [Pitest Report](build/reports/pitest/index.html)
![Pitest report screenshot](readme_images/final_delivery_readme/pitest.png)
Figure 13 - Pitest report screenshot
