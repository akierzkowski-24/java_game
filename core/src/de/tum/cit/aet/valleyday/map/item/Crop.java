package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;


/**
 * Base class for all crops in the game.
 * Handles growth stages, timing logic, and harvest readiness.
 * Concrete crops only need to define their visual appearance.
 */
public abstract class Crop implements Drawable {

    private final int x;
    private final int y; 
    protected float elapsedTime;
    // An attribute to track the crop's growth stage
    protected int cropStage = 0;
    private float cropTimer = 0f;
    private boolean readyToCollect = false;
    
    /**
     * Creates a crop at a fixed tile position.
     *
     * @param x x tile coordinate
     * @param y y tile coordinate
     */
    public Crop(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public abstract TextureRegion getCurrentAppearance();

    /**
     * updates the crop's growth stage over time
     * goes from seed (0) -> sprout (1) -> mature (2) -> rotten (3)
     * 
     * @param frameTime time passed since last update
     */
    public void tick(float frameTime) {
        elapsedTime += frameTime;

        if (cropStage == 0 && elapsedTime >= 20f) {
            cropStage = 1;
            elapsedTime = 0;
        } else if (cropStage == 1 && elapsedTime >= 30f) {
            cropStage = 2;
            elapsedTime = 0;
            readyToCollect = true;
        } 
        if (cropStage == 2){
            cropTimer += frameTime;
        }
        if (cropTimer > 60f) {
            cropStage = 3;
            // set the crop to rotten
            readyToCollect = false;
        }

    }
    
    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }

    public int getCropStage() {
        return cropStage;
    }

    public void setCropStage(int cropStage) {
        this.cropStage = cropStage;
    }

    public float getCropTimer() {
        return cropTimer;
    }

    public void setCropTimer(float cropTimer) {
        this.cropTimer = cropTimer;
    }

    public boolean isReadyToCollect() {
        return readyToCollect;
    }

    public void setReadyToCollect(boolean readyToCollect) {
        this.readyToCollect = readyToCollect;
    }

    

}
