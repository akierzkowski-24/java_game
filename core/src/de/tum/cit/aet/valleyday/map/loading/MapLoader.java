package de.tum.cit.aet.valleyday.map.loading;

import com.badlogic.gdx.files.FileHandle;

import java.util.Random;

/**
 * Loads a Valley Day map from a .properties file.
 * has the format: x,y=type
 */
public class MapLoader {

    private final Random random = new Random();

    /**
     * Checks whether a line should be skipped (empty or comment).
     */
    private boolean shouldSkipLine(String line) {
        return line.isEmpty() || line.startsWith("#");
    }
    
    /**
     * Loads and parses a map file into a {@link MapBlueprint}.
     *
     * @param file map file handle
     * @return parsed map blueprint
     */
    public MapBlueprint load(FileHandle file) {
        String fileText = file.readString();
        String[] lines = fileText.split("\\r?\\n");

        MapBlueprint data = new MapBlueprint();

        for (String rawLine : lines) {
            String line = rawLine.trim();

            // Skip over empty lines and comments
            if (shouldSkipLine(line)) continue;

            handleLine(line, data);
        }

        // If no exit was given, hide it under random debris
        data.addExitIfMissing(random);

        return data;
    }

    private void handleLine(String line, MapBlueprint data) {
        int eqPos = line.indexOf('=');
        if (eqPos < 0) {
            return;
        }

        String coordPart = line.substring(0, eqPos).trim();   // "x,y"
        String typePart  = line.substring(eqPos + 1).trim();  // "type"

        int commaPos = coordPart.indexOf(',');
        if (commaPos < 0) {
            return;
        }

        int x = Integer.parseInt(coordPart.substring(0, commaPos).trim());
        int y = Integer.parseInt(coordPart.substring(commaPos + 1).trim());
        int type = Integer.parseInt(typePart);

        data.addTile(x, y, type);
    }
}