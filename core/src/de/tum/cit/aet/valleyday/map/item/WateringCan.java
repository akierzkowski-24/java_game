package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A Watering Can is a static object, that the player can pick up
 * It brings rotten crops back to maturity
 */
public class WateringCan extends GeneralObject{


    /**
     * Create a WateringCan at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    public WateringCan(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.WATERING_CAN;
    }

 
}
