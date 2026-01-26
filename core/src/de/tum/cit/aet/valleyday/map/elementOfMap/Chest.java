package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A chest is a static object with a hitbox, so the player cannot walk through it.
 */
public class Chest extends ElementWithHitbox {

    private boolean opened = false;
    
    public Chest(World world, int x, int y) {
        super(world, x, y);
    }
    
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
