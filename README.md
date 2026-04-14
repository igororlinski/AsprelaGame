# The Asprela RPG

Asprela is a simple, retro-styled **console game with text graphics**, inspired by early Zelda games, as well as Fallout and tabletop RPGs. It is built with **Java** and its **Lanterna** console library. 

![Screenshot 1](readme_images/asprela1.png) ![Screenshot 2](readme_images/asprela2.png)

*Screenshots from the game's exploration phase*

The aim of this project was to focus on the technical side of development, making its elements thought-out, seperated and organised. This is achieved through an MVC structure, extensive design pattern usage and overall adherence to design principles. The crucial elements of the code are also thoroughly covered with tests. All of this combined significantly facilitates the game's further development.

**The game's main mechanics are:**
- exploring the world's environment by moving the hero with arrow keys,
- engaging enemies in dexterity-testing fighting mechanics,
- talking to NPCs with branching dialogue options,
- collecting items scattered throughout the world.

![Gif 1](readme_images/asprela1.gif)

*Example of exploration gameplay*

## Game mechanics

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

![Gif 2](readme_images/asprela2.gif)

*Example of combat gameplay*

## Project structure and design

### Used technologies

The game was built with *Java* and its GUI was created with *[Lanterna library](https://github.com/mabe02/lanterna)*. 
The tests were done in JUnit 5 and Mockito, with mutation testing done in Pitest.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)

### Design patterns

The game is based on a **Model-View-Controller** structure. The GUI rendering logic is kept separate from the game mechanics, so it would be easy to implement different graphics.

The project's structure features design patterns such as:

- **Command pattern** - for the button controls,
- **State pattern** - for different game phases/screens, such as exploration, dialogue, combat, inventory, etc.,
- **Observer pattern** - for changing the HP bar on damage taken, showing notifications about picking up items, ending game on hero's death,
- **Factory pattern** - for populating map with entities (items, npcs, enemies).

## Tests

The project heavily uses test and most of its development revolved around them. The unit test coverage is high and thorough. Mock tests and mutation testing were also present.

![Test](readme_images/test.png)

*Test coverage*
