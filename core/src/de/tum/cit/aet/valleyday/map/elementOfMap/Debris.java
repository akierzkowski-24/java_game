package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.item.ItemUnderDebris;
import de.tum.cit.aet.valleyday.texture.Textures;



public class Debris extends ElementWithHitbox{

    private final ItemUnderDebris itemUnderDebris;
    
    
    public Debris(World world, int x, int y, ItemUnderDebris itemUnderDebris) {
        super(world, x, y);
        this.itemUnderDebris = itemUnderDebris;
    }

    // Specific method for removal of the debris with the corresponding hitbox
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
