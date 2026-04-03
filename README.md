## LDTS_0308 – "Asprela"

Asprela is a classic RPG game inspired by titles such as the original Zelda and Fallout games. The player becomes a hero, who has just woken up from a deep slumber in the depths of a magical fantasy world. You don't remember anything and Asprela has changed a lot since the last time you were alive... Will you be able to find your place in this new, odd world?

**The game's main mechanics are:**
- exploring the world's environment by moving the hero with arrow keys,
- engaging enemies in dexterity-testing fighting mechanics,
- talking to NPCs with branching dialogue options,
- collecting items scattered throughout the world.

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