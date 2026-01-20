package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Contains all texture constants used in the game.
 * It is good practice to keep all textures and animations in constants to avoid loading them multiple times.
 * These can be referenced anywhere they are needed.
 */
public class Textures {
    
    public static final TextureRegion FLOWERS = SpriteSheet.BASIC_TILES.at(2, 5);

    public static final TextureRegion CHEST = SpriteSheet.BASIC_TILES.at(5, 5);
    public static final TextureRegion SNAIL_1 = SpriteSheet.SNAIL.at(1, 1);
    public static final TextureRegion DEBRIS = SpriteSheet.BASIC_TILES.at(3, 3);
    public static final TextureRegion EXIT = SpriteSheet.FENCE_GATE.at(1, 1);
    public static final TextureRegion FENCE = SpriteSheet.FARM_THINGS.at(7, 2);

    public static final TextureRegion BIRDY = SpriteSheet.CREATURES.at(14, 3);
    
    public static final TextureRegion WATERING_CAN = SpriteSheet.BASICS.at(2, 11);
    public static final TextureRegion FERTILIZER = SpriteSheet.FERTILIZER.at(1, 1);
    private static final TextureRegion SHOVEL_TOP_PART = SpriteSheet.BASICS.at(2, 6);

    public static final TextureRegion[] CARROT_STAGES = {
        SpriteSheet.BASICS.at(6, 9),
        SpriteSheet.BASICS.at(5, 9),
        SpriteSheet.BASICS.at(4, 9)
    };

    public static final TextureRegion LOG = SpriteSheet.TILEMAP.at(9, 11);
    public static final TextureRegion FENCE_TL = SpriteSheet.TILEMAP.at(4, 9);
    public static final TextureRegion FENCE_ML = SpriteSheet.TILEMAP.at(5, 9);
    public static final TextureRegion FENCE_BL = SpriteSheet.TILEMAP.at(6, 9);
    public static final TextureRegion FENCE_MM = SpriteSheet.TILEMAP.at(4, 10);
    public static final TextureRegion FENCE_TR = SpriteSheet.TILEMAP.at(4, 11);
    public static final TextureRegion FENCE_MR = SpriteSheet.TILEMAP.at(5, 11);
    public static final TextureRegion FENCE_BR = SpriteSheet.TILEMAP.at(6, 11);



    

    // creating a whole region
    public static final TextureRegion SHOVEL = new TextureRegion(
            SHOVEL_TOP_PART.getTexture(), // Get the full "basics.png" texture from the region
            SHOVEL_TOP_PART.getRegionX(), // Start X 
            SHOVEL_TOP_PART.getRegionY(), // Start Y 
            19, 
            38 
    );


    
}
