package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * A class for general object types
 */
public abstract class GeneralObject implements Drawable {
    
    //can store the position directly.
    public final float x;
    public final float y;

    /**
     * Create an object at the given position.
     *
     * @param x     The X position.
     * @param y     The Y position.
     */
    public GeneralObject(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // for the subclasses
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
