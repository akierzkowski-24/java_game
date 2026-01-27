package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents the entrance of the map - a teleport
 */
public class Entrance extends GeneralObject {

    /**
     * Create an Entrance at the given position.
     * 
     * @param x The X position.
     * @param y The Y position.
     */
    public Entrance(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.ENTRANCE;
    }

}
