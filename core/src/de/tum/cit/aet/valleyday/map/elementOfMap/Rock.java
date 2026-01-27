package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.loading.ItemUnderDebris;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
* Represents a rock tile on the map.
* Rocks block movement and may hide an item underneath,
* but can only be removed if the player has a shovel.
*/
public class Rock extends ElementWithHitbox{
    
    private final ItemUnderDebris itemUnderDebris;
    

    /**
     * Creates a rock tile at a fixed tile position.
     *
     * @param world           Box2D world used for collision handling
     * @param x               x tile position
     * @param y               y tile position
     * @param itemUnderDebris item hidden under this rock (if any)
     */
    public Rock(World world, int x, int y, ItemUnderDebris itemUnderDebris) {
        super(world, x, y);
        this.itemUnderDebris = itemUnderDebris;
    }

    /**
     * Removes the rock hitbox from the physics world.
     * Called when the player removes the rock using a shovel.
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
        return Textures.ROCK;
    }

    public ItemUnderDebris getItemUnderDebris() {
        return itemUnderDebris;
    }    
}
