package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A scarecrow is a static object that scares animals within a certain range.
 * While visible, animals will avoid tiles close to the scarecrow.
 */
public class Scarecrow extends GeneralObject {

    private boolean visible;

    /**
     * Create a Scarecrow at the given position.
     * 
     * @param x The X position.
     * @param y The Y position.
     */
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
