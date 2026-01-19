package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Carrot extends Crop {
    
    public Carrot(int x, int y) {
       super(x, y);
    }

    // Loads the carrot in its current growth stage
    @Override
    public TextureRegion getCurrentAppearance() {
        return switch(cropStage){
            case 0 -> Textures.CARROT_STAGES[0];
            case 1 -> Textures.CARROT_STAGES[1];
            case 2 -> Textures.CARROT_STAGES[2];
            case 3 -> Textures.CARROT_STAGES[3];
            default -> Textures.CARROT_STAGES[0];
        };
    }
    // Updates the cropStage based on how much time has passed
    public void tick(float frameTime) {
        super.elapsedTime += frameTime;

        if (cropStage == 0 && elapsedTime >= 20f) {
            cropStage = 1;
            elapsedTime = 0;
        }
        if (cropStage == 1 && elapsedTime >= 40f) {
            cropStage = 2;
            elapsedTime = 0;
        }
        if (cropStage == 2 && elapsedTime >= 60f) {
            cropStage = 3;
            elapsedTime = 0;
        }
        
    }
    

}
