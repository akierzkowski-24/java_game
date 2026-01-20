package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.map.item.GeneralObject;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * flowers are a static object in the background
 */
public class Flowers extends GeneralObject {

    /**
     * Create flowers at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    public Flowers(float x, float y) {
        super(x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FLOWERS;
    }

}
