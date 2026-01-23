package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;



public abstract class Crop implements Drawable {

    private final int x;
    private final int y; 
    protected float elapsedTime;
    // An attribute to track the crop's growth stage
    protected int cropStage = 0;
    private float cropTimer = 0f;
    private boolean readyToCollect = false;
    
    public Crop(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public abstract TextureRegion getCurrentAppearance();

    // Updates the cropStage based on how much time has passed
    public void tick(float frameTime) {
        elapsedTime += frameTime;

        // 0 is seeds, 1 is sprout, 2 is mature, 3 is rotten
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
