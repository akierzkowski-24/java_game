package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A SpeedBoost is a static object, that the player can pick up,
 * boosts a player by 1.5x after pick up
 */
public class SpeedBoost extends GeneralObject {

    /**
     * Create a SpeedBoosts at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    public SpeedBoost(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SPEED_BOOST;
    }
}
