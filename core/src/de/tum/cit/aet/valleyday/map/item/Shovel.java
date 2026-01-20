package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A shovel is a static object, that the player can pick up
 */
public class Shovel extends GeneralObject {

    /**
     * Create a Shovel at the given position.
     * 
     * @param x The X position.
     * @param y The Y position.
     */
    public Shovel(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SHOVEL;
    }

}
