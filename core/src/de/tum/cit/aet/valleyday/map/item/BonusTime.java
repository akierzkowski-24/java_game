package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A BonusTime is a static object, that the player can pick up
 * it adds 30 seconds to daylightTimer
 */
public class BonusTime extends GeneralObject {

    /**
     * Create a BonusTime at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    public BonusTime(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.BONUS_TIME;
    }
}
