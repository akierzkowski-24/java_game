package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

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
        return Textures.DEBRIS;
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
