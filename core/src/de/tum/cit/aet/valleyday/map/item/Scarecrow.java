package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A BonusTime is a static object, that the player can pick up
 */
public class Scarecrow extends GeneralObject {

    /**
     * Create a BonusTime at the given position.
     * 
     * @param x The X position.
     * @param y The Y position.
     */
    private boolean visible;

    public Scarecrow(float x, float y, boolean isVisible) {
        super(x, y);
        this.visible = isVisible;
        
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        if (visible){
            return Textures.SCARECROW;
        }
        return null;
    }

    public boolean isVisible() {
        return visible;
    }

    
}
