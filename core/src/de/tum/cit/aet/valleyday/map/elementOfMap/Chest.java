package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A chest is a static object with a hitbox, so the player cannot walk through it.
 */
public class Chest extends ElementWithHitbox {

    private boolean opened = false;

    /**
     * Creates a chest at a fixed tile position.
     * The chest blocks movement and can later be opened.
     *
     * @param world Box2D world for collision handling
     * @param x     x tile position
     * @param y     y tile position
     */
    public Chest(World world, int x, int y) {
        super(world, x, y);
    }
    
    /**
     * Returns the correct chest texture depending on its state.
     *
     * @return closed or opened chest texture
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        if (!opened){
            return Textures.CHEST;
        }
        else{
            return Textures.CHEST_OPENED;
        }
       
    }

    public boolean isOpened() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }

    

}
