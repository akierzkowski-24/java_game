package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents the exit tile of the map.
 * 
 * Once revealed from debris, the player can step onto this tile
 * to finish the game after meeting the harvest quota.
 */
public class Exit extends GeneralObject {

    /**
     * Create a Exit at the given position.
     * 
     * @param x The X position.
     * @param y The Y position.
     */
    public Exit(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.STAIRS_EXIT;
    }

}
