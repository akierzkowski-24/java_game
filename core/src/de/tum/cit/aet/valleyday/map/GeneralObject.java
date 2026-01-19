package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * A WateringCan is a static object with a hitbox, so the player cannot walk
 * through
 * it.
 */
public abstract class GeneralObject implements Drawable {

    // We would normally get the position from the hitbox, but since we don't need
    // to move the WateringCan, we can store the position directly.
    public final float x;
    public final float y;

    /**
     * Create a WateringCan at the given position.
     * 
     * @param world The Box2D world to add the WateringCan's hitbox to.
     * @param x     The X position.
     * @param y     The Y position.
     */
    public GeneralObject(float x, float y) {
        this.x = x;
        this.y = y;
        // Since the hitbox never moves, and we never need to change it, we don't need
        // to store a reference to it.
    }

    @Override
    public abstract TextureRegion getCurrentAppearance();

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }
}
