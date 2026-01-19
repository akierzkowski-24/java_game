package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;



public abstract class Crop implements Drawable {

    private final int x;
    private final int y; 
    protected float elapsedTime;
    // An attribute to track the crop's growth stage
    protected int cropStage = 0;
    
    public Crop(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public abstract TextureRegion getCurrentAppearance();

    public abstract void tick(float frameTime);
    
    @Override
    public float getX() {
        return x;
    }
    
    @Override
    public float getY() {
        return y;
    }


}
