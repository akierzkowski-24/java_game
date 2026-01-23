package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Carrot extends Crop {
    
    public Carrot(int x, int y) {
       super(x, y);
    }

    // Loads the carrot in its current growth stage
    @Override
    public TextureRegion getCurrentAppearance() {
        return switch(super.cropStage){
            case 0 -> Textures.CARROT_STAGES[0];
            case 1 -> Textures.CARROT_STAGES[1];
            case 2 -> Textures.CARROT_STAGES[2];
            case 3 -> Textures.CARROT_STAGES[3];
            case 4 -> Textures.CARROT_STAGES[4];
            default -> Textures.CARROT_STAGES[0];
        };
    }
    
    

}
