package de.tum.cit.aet.valleyday.map.item;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Concrete crop implementation for carrots.
 * Uses different textures depending on the current growth stage.
 */
public class Carrot extends Crop {
    
    public Carrot(int x, int y) {
       super(x, y);
    }

    /**
     * Loads the carrot texture based on its current growth stage.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return switch(super.cropStage){
            case 0 -> Textures.CARROT_STAGES[0];
            case 1 -> Textures.CARROT_STAGES[1];
            case 2 -> Textures.CARROT_STAGES[2];
            // rotten
            case 3 -> Textures.CARROT_STAGES[3];
            default -> Textures.CARROT_STAGES[0];
        };
    }
    
    

}
