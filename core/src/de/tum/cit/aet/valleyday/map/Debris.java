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
    
    public Debris(int x, int y) {
        this.x = x;
        this.y = y;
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
}
