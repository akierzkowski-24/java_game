package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.loading.ItemUnderDebris;
import de.tum.cit.aet.valleyday.texture.Textures;


/**
 * Represents a removable debris tile on the map.
 * Debris blocks movement and may hide an item underneath
 * that gets revealed when the debris is removed.
 */
public class Debris extends ElementWithHitbox{

    private final ItemUnderDebris itemUnderDebris;
    
    /**
     * Creates a debris tile at a fixed tile position.
     *
     * @param world          Box2D world used for collision handling
     * @param x              x tile position
     * @param y              y tile position
     * @param itemUnderDebris item hidden under this debris (if any)
     */
    public Debris(World world, int x, int y, ItemUnderDebris itemUnderDebris) {
        super(world, x, y);
        this.itemUnderDebris = itemUnderDebris;
    }

    /**
     * Removes the debris hitbox from the physics world.
     * Called when the player finishes removing the debris.
     *
     * @param world Box2D world the body belongs to
     */
    public void destroyBody(World world) {
        if (super.body != null) {
            world.destroyBody(super.body);
            super.body = null;
        }
    }
    
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SAND;
    }

    public ItemUnderDebris getItemUnderDebris() {
        return itemUnderDebris;
    }    

}
