package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.texture.Textures;


/**
 * A Heads-Up Display (HUD) that displays information on the screen.
 * It uses a separate camera so that it is always fixed on the screen.
 */
public class Hud {
    
    /** The SpriteBatch used to draw the HUD. This is the same as the one used in the GameScreen. */
    private final SpriteBatch spriteBatch;
    /** The font used to draw text on the screen. */
    private final BitmapFont font;
    /** The camera used to render the HUD. */
    private final OrthographicCamera camera;
    // The GameMap
    private final GameMap map;
    
    public Hud(SpriteBatch spriteBatch, BitmapFont font, GameMap map) {
        this.spriteBatch = spriteBatch;
        this.font = font;
        this.camera = new OrthographicCamera();
        this.map = map;
    }
    
    /**
     * Renders the HUD on the screen.
     * This uses a different OrthographicCamera so that the HUD is always fixed on the screen.
     */
    public void render() {
        // Render from the camera's perspective
        spriteBatch.setProjectionMatrix(camera.combined);
        // Start drawing
        spriteBatch.begin();
        // Draw the HUD elements
        font.draw(spriteBatch, "Time Left: " + Math.round(map.getRemainingDaylight()) , 10, Gdx.graphics.getHeight() - 40);
        font.draw(spriteBatch, "Press Esc to Pause!", 10, Gdx.graphics.getHeight() - 10);
        if (map.getPlayer().hasShovel()){
            spriteBatch.draw(Textures.SHOVEL, 0, Gdx.graphics.getHeight() - 140, 40, 40);
        }
        if (map.getPlayer().isCollectedSpeedBoost()){
            spriteBatch.draw(Textures.SPEED_BOOST, 50, Gdx.graphics.getHeight() - 140, 40, 40);
        }
        font.draw(spriteBatch, "Crops harvested: " + Math.round(map.getPlantsHarvested()) + "/" + map.getHarvestQuota() , 10, Gdx.graphics.getHeight() - 70);
        
        // Finish drawing
        spriteBatch.end();
    }
    
    /**
     * Resizes the HUD when the screen size changes.
     * This is called when the window is resized.
     * @param width The new width of the screen.
     * @param height The new height of the screen.
     */
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }
    
}
