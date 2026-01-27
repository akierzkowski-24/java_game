package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Enumerates all spritesheets used in the game and provides helper methods for grabbing texture regions from them.
 * It is assumed that every spritesheet has some standard grid size which can be used for easier coordinate specification.
 * See the assets/texture folder for the actual texture files (plus some more samples which are not enumerated here).
 * Feel free to add your own spritesheets and use them in the game!
 *
 * @see Texture a whole image
 * @see TextureRegion a part of an image
 */
public enum SpriteSheet {
    
    /** The character spritesheet, which has a grid size of 16x32. */
    CHARACTER("character.png", 16, 32),

    /** A wider version of the character spritesheet with a grid size of 32x32. */
    WIDE_CHARACTER("character.png", 32, 32),

    /** The basic tiles spritesheet, which has a grid size of 16x16. */
    BASIC_TILES("basictiles.png", 16, 16),

    ENTRANCE("bronze_teleport.png", 16, 16),

    /** The basics spritesheet with a grid size of 19x19. */
    BASICS("basics.png", 19, 19),

    /** The creatures spritesheet with a grid size of 17x17. */
    CREATURES("creatures.png", 17, 17),

    /** The snail spritesheet with a grid size of 41x33. */
    SNAIL("snail.png", 41, 33),

    /** The harvest animation spritesheet with a grid size of 16x16. */
    HARVEST("harvest.png", 16, 16),

    /** The farm-related spritesheet used for fences and decorations, grid size 16x16. */
    FARM_THINGS("farmthings.png", 16, 16),

    /** The fence and gate spritesheet with a grid size of 48x24. */
    FENCE_GATE("Fance_Gate.png", 48, 24),

    /** The fertilizer item spritesheet with a grid size of 16x16. */
    FERTILIZER("bronze_fertilizer_16x16.png", 16, 16),

    /** The packed tilemap spritesheet with a grid size of 16x16. */
    TILEMAP("tilemap_packed.png", 16, 16),

    /** The soil tile spritesheet with a grid size of 16x16. */
    SOIL("SOIL.png", 16, 16),

    /** The carrot seed spritesheet with a grid size of 16x16. */
    CARROT_SEED("carrotSeed.png", 16, 16),

    /** The debris tiles spritesheet with a grid size of 16x16. */
    DEBRIS_TILES("debrisTiles.png", 16, 16),

    /** The bonus time item spritesheet with a grid size of 16x16. */
    BONUS_TIME("bonusTime.png", 16, 16),

    /** The speed boost item spritesheet with a grid size of 16x16. */
    SPEED_BOOSTER("speedBooster.png", 16, 16);




    
    private final Texture spritesheet;
    private final int width;
    private final int height;
    
    /**
     * Constructor for each variant of this enum.
     * Every SpriteSheet has a corresponding file, width, and height.
     * @param filename the filename of the spritesheet
     * @param width the width of a single grid cell
     * @param height the height of a single grid cell
     */
    SpriteSheet(String filename, int width, int height) {
        this.spritesheet = new Texture(Gdx.files.internal("texture/" + filename));
        this.width = width;
        this.height = height;
    }
    
    /**
     * Returns the TextureRegion at the specified row and column (1-based coordinates)
     * according to the grid specified by {@code this.width} and {@code this.height}.
     * This method assumes the size of the texture to be a single grid cell.
     * Keep in mind that since spritesheet textures typically start in the top-left corner,
     * the row index starts at 1 at the top and the column index starts at 1 on the left.
     *
     * @param row the row of the texture to fetch, starting from 1 at the TOP of the spritesheet
     * @param column the column of the texture to fetch, starting from 1 on the LEFT of the spritesheet
     * @return the texture
     */
    public TextureRegion at(int row, int column) {
        return new TextureRegion(
                spritesheet,
                (column - 1) * this.width,
                (row - 1) * this.height,
                this.width,
                this.height
        );
    }
    
}
