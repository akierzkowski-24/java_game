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
    
    public static final TextureRegion WATERING_CAN = SpriteSheet.BASICS.at(2, 11);
    public static final TextureRegion FERTILIZER = SpriteSheet.FERTILIZER.at(1, 1);
    private static final TextureRegion shovelTopPart = SpriteSheet.BASICS.at(2, 6);

    // 2. Create a NEW region that starts at the top part's X,Y but is twice as tall
    public static final TextureRegion SHOVEL = new TextureRegion(
            shovelTopPart.getTexture(), // Get the full "basics.png" texture from the region
            shovelTopPart.getRegionX(), // Start X (pixel coordinate of the top tile)
            shovelTopPart.getRegionY(), // Start Y (pixel coordinate of the top tile)
            19, // Width (1 tile)
            38 // Height (2 tiles combined)
    );


    
}
