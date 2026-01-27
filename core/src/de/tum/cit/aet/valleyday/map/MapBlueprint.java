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
 * Pure data holder for parsed map information.
 * Stores tile positions, hidden items, and spawn points.
 */
public class MapBlueprint {
    private final Set<Position> fences = new HashSet<>();
    private final Set<Position> debris = new HashSet<>();
    private final List<Position> animalSpawnPositions = new ArrayList<>();
    private final Map<Position, ItemUnderDebris> itemsUnderDebris = new HashMap<>();

    private Position entrance;
    private Position exit;
    private boolean exitDefined = false;

    private int maxX = 0;
    private int maxY = 0;

    /**
     * Adds one tile entry from the map file to this blueprint.
     * @param x tile x coordinate
     * @param y tile y coordinate
     * @param type object type (0..9)
     */
    public void addTile(int x, int y, int type) {
        Position pos = new Position(x, y);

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
     *
     * @param random random generator used to choose the debris tile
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