package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents the exit tile of the map.
 * 
 * Once revealed from debris, the player can step onto this tile
 * to finish the game after meeting the harvest quota.
 */
public class Exit implements Drawable {

    // We would normally get the position from the hitbox, but since we don't need
    // to move the Exit, we can store the position directly.
    private final float x;
    private final float y;

    /**
     * Create a Exit at the given position.
     * 
     * @param world The Box2D world to add the Exit's hitbox to.
     * @param x     The X position.
     * @param y     The Y position.
     */
    public Exit(float x, float y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.STAIRS_EXIT;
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
