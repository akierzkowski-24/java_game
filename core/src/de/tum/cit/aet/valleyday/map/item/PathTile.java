package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A chest is a static object with a hitbox, so the player cannot walk through it.
 */
public class PathTile extends GeneralObject {
    
    public PathTile(int x, int y) {
        super(x, y);
    }
    
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.PATH;
    }
}
