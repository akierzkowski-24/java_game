package de.tum.cit.aet.valleyday.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import de.tum.cit.aet.valleyday.map.item.ItemUnderDebris;

/**
 * Pure data holder for map information
 */
public class MapBlueprint {
    //Position of indestructible tiles
    private final Set<Position> fences = new HashSet<>();
    private final Set<Position> debris = new HashSet<>();
    //Postiion of the wildlife
    private final List<Position> animalSpawnPositions = new ArrayList<>();
    // Items hidden under debris tiles
    private final Map<Position, ItemUnderDebris> itemsUnderDebris = new HashMap<>();

    //Starting position of the player
    private Position entrance;
    //position of the exit
    private Position exit;

    //tells if the exit was given in the file of the map
    private boolean exitDefined = false;

    // Map bounds
    private int maxX = 0;
    private int maxY = 0;

    /**
     * Adds one tile entry from the map file to this blueprint.
     * @param x tile x coordinate
     * @param y tile y coordinate
     * @param type object type (0..7)
     */
    public void addTile(int x, int y, int type) {
        Position pos = new Position(x, y);

        // Updates bounds
        maxX = Math.max(maxX, x);
        maxY = Math.max(maxY, y);

        switch (type) {
            case 0:
                fences.add(pos);
                break;

            case 1:
                debris.add(pos);
                break;

            case 2:
                entrance = pos;
                break;

            case 3:
                animalSpawnPositions.add(pos);
                break;

            case 4:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.EXIT);
                exit = pos;
                exitDefined = true;
                break;

            case 5:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.FERTILIZER);
                break;

            case 6:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.WATERING_CAN);
                break;

            case 7:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.SHOVEL);
                break;
            case 8:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.BONUS_TIME);
                break;
            case 9:
                debris.add(pos);
                itemsUnderDebris.put(pos, ItemUnderDebris.SPEED_BOOST);
                break;

            default:
                break;
        }
    }

    /**
     * If the map file did not give an exit, generate one under random debris.
     */
    public void addExitIfMissing(Random random) {
        if (exitDefined) return;
        if (debris.isEmpty()) {
            throw new IllegalStateException("No debris to hide exit under.");
        }

        List<Position> debrisList = new ArrayList<>(debris);
        Position chosen = debrisList.get(random.nextInt(debrisList.size()));

        itemsUnderDebris.put(chosen, ItemUnderDebris.EXIT);
        exit = chosen;
    }


    // Getters

    public Position getEntrance() {
        return entrance;
    }

    public Position getExit() {
        return exit;
    }

    public Set<Position> getFences() {
        return fences;
    }

    public Set<Position> getDebris() {
        return debris;
    }

    public List<Position> getAnimalSpawnPositions() {
        return animalSpawnPositions;
    }

    public Map<Position, ItemUnderDebris> getItemsUnderDebris() {
        return itemsUnderDebris;
    }

    /**
     * Map width in tiles
     */
    public int getWidth() {
        return maxX + 1;
    }

    /**
     * Map height in tiles
     */
    public int getHeight() {
        return maxY + 1;
    }
}