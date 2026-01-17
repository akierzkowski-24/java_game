package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.*;
import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A WateringCan is a static object with a hitbox, so the player cannot walk through
 * it.
 */
public class WateringCan implements Drawable {

    // We would normally get the position from the hitbox, but since we don't need
    // to move the WateringCan, we can store the position directly.
    private final float x;
    private final float y;

    /**
     * Create a WateringCan at the given position.
     * 
     * @param world The Box2D world to add the WateringCan's hitbox to.
     * @param x     The X position.
     * @param y     The Y position.
     */
    public WateringCan(float x, float y) {
        this.x = x;
        this.y = y;
        // Since the hitbox never moves, and we never need to change it, we don't need
        // to store a reference to it.
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.WATERING_CAN;
    }

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }
}
