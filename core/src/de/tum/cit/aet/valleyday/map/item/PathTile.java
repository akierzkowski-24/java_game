package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a walkable path tile on the map.
 * Path tiles are purely visual and help structure the map layout.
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
