package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A Fertilizer is a static object, that the player can pick up
 */
public class Fertilizer extends GeneralObject {

    /**
     * Create a Fertilizer at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    public Fertilizer(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FERTILIZER;
    }
}
