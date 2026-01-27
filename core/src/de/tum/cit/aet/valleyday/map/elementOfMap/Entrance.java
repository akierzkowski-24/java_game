package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents the entrance of the map - a teleport
 */
public class Entrance implements Drawable {

    private final float x;
    private final float y;

    /**
     * Create an Entrance at the given position.
     * 
     * @param world The Box2D world to add the Exit's hitbox to.
     * @param x     The X position.
     * @param y     The Y position.
     */
    public Entrance(float x, float y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.ENTRANCE;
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
