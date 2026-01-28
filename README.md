# Valley Day
Valley Day is a 2D tile-based farming and survival game built with LibGDX.
The player explores a map, plants and harvests crops, collects tools and power-ups,
and avoids or shoos (scares) animals while racing against a limited daylight timer.

The game is structured around LibGDX Screens and a central GameMap that stores all
game state and entities.

## Project Structure
The project is organized into the following main packages:

- 'assets/' 
Contains all game assets such as textures, audio files, and UI skins.
- 'core/' 
Main game logic module.
- 'core/src/de/tum/cit/aet/valleyday' 
Root package of the game source code.
- 'core/src/de/tum/cit/aet/valleyday/audio'
Handles background music and sound effects.
- 'core/src/de/tum/cit/aet/valleyday/map'
Contains the game world logic, including map representation, player interactions, animals, items, and map loading.
- 'core/src/de/tum/cit/aet/valleyday/screen'
All game screens (menu, gameplay, HUD, victory, and game over).
- 'core/src/de/tum/cit/aet/valleyday/texture'
Texture, spritesheet, animation, and drawable abstractions.
- 'desktop/'
Desktop launcher configuration.
- 'maps/'
Custom `.properties` map files that can be loaded at runtime.

## Core Game Architecture
ValleyDayGame (extends Game)
 -> Screens (implement Screen)
   -> MenuScreen
   -> GameScreen
   -> VictoryScreen
   -> GameOverScreen


 -> GameMap
    -> Player
    -> Interactions

    -> Animals
      -> Animal
        -> Snail
        -> Birdy
        -> Chicken

    -> Crops
      -> Crop
        -> Carrot

    -> Map Elements / Objects
      -> ElementWithHitbox
        -> Chest
        -> Debris
        -> Fence
        -> Rock
       -> GeneralObject
        -> BonusTime
        -> Exit
        -> Entrance
        -> Fertilizer
        -> PathTile
        -> Scarecrow
        -> Shovel
        -> Soil
        -> SpeedBoost
        -> WateringCan

 -> Map Loading / Data
   -> MapLoader
   -> MapBlueprint
   -> ItemUnderDebris
   -> Position

## How to Run the Game
Java version 17 is required to run the game.

Open a terminal in the project root directory.

Run the desktop launcher using Gradle:
 - On mac: ./gradlew desktop:run
 - On windows: gradlew desktop:run

Loading a Map
 - From the menu, click Load Map
 - Select a .properties file from the maps/ folder
 - The game will start using the selected map

## Controls
Arrow keys: Move player
S: Shoo(scare) away a Wildlife
R: interaction with the chest and scarecrow placement
A: plant seeds, harvest mature crops
D: destroy debris (may be sand or rock, rocks require a shovel.)

## Game Mechanics

- Daylight Timer:
  - The player must complete objectives before time runs out.
  - Bonus Time items add +30 seconds

- Chest:
  - Can be opened and gives player a scarecrow

- Crops:
  - Can be planted, grown, fertilized, watered, and harvested.
  - Can be destroyed by animals

- Animals:
  - Animals move autonomously and may destroy crops.
  - When shooed, animals:
    - Enter a temporary movement state
    - Cannot destroy crops
    - Are removed from the game after a short delay

- Items:
  - Fertilizer: increases crop's growth stage by 1 stage
  - Watering Can: brings rotten crop back to mature phase
  - Shovel: Speeds up players normal debris destruction speed and allows for rock debris removal
  - Bonus Time: Adds 30 seconds to the Daylight Timer
  - Speed Boost: speeds up the players speed by 1.5x
  - Scarecrow: can be found in a chest

- Exit:
 - There is one exit hidden under a debris, essential for victory

- Entrance:
  - There is one entrance teleport where the player appears at the beginning of the game

- Camera & Effects:
  - Camera follows the player.
  - Camera freezes when the player is touched by an animal.

- Win/Loss Conditions:
  - Win: Harvest enough crops and reach the exit.
  - Lose: Time runs out or animal encounter timer exceeds the limit.
## Map format
Maps are defined using .properties files.
This is a lightweight text-based format where each line describes one object on the map.
Each entry consists of a coordinate and an object type, separated by =
Like so: x,y = type
Key types:

- '0' Fence (indestructible)
- '1' Debris (sand pile or rock)
- '2' Entrance (player start)
- '3' Wildlife visitor (wildlife visitor)
- '4' Exit (hidden under debris)
- '5' Fertilizer (hidden under debris)
- '6' Watering Can (hidden under debris)
- '7' Shovel (hidden under debris)
- '8' Bonus time (hidden under debris)
- '9' Speed boost (hidden under debris)

## Notes for Reviewers
- The camera intentionally freezes when the player is touched by an animal to visually emphasize the encounter.
- Player interactions (harvesting, planting, picking up items, shooing animals) are handled in the Interactions class to keep responsibilities clearly separated.
- The template originally referenced de.tum.cit.ase.valleyday.DesktopLauncher, but our project uses the package de.tum.cit.aet.valleyday. We updated the build.gradle to match our code structure so the project runs correctly
