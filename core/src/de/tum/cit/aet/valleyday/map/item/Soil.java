package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Soil is a static object in the background
 */
public class Soil extends GeneralObject {

    /**
     * Create Soil at the given position.
     * 
     * @param x     The X position.
     * @param y     The Y position.
     */
    GameMap map;
    public Soil(float x, float y, GameMap map) {
        super(x, y);
        this.map = map;
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SOIL;
    }

}
