package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.map.item.ItemUnderDebris;
import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;



public class Debris implements Drawable {

    private final int x;
    private final int y; 
    private final ItemUnderDebris itemUnderDebris;
    
    public Debris(int x, int y, ItemUnderDebris itemUnderDebris) {
        this.x = x;
        this.y = y;
        this.itemUnderDebris = itemUnderDebris;
    }

    
    
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.LOG;
    }
    
    
    @Override
    public float getX() {
        return x;
    }
    
    @Override
    public float getY() {
        return y;
    }

    public ItemUnderDebris getItemUnderDebris() {
        return itemUnderDebris;
    }    
}
