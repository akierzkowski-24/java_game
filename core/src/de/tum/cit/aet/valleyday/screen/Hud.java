package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * A Heads-Up Display (HUD) that displays information on the screen.
 * It uses a separate camera so that it is always fixed on the screen.
 */
public class Hud {

    /**
     * The SpriteBatch used to draw the HUD. This is the same as the one used in the
     * GameScreen.
     */
    private final SpriteBatch spriteBatch;
    /** The font used to draw text on the screen. */
    private final BitmapFont font;
    /** The camera used to render the HUD. */
    private final OrthographicCamera camera;

    private final GameMap map;

    private String popupMessage = "";
    private float popupTimer = 0f;
    private static final float POPUP_DURATION = 2.0f;
    private Color popupColor = Color.GREEN;
    private float bonusTimePopupTimer = 0f;
    

    public Hud(SpriteBatch spriteBatch, BitmapFont font, GameMap map) {
        this.spriteBatch = spriteBatch;
        this.font = font;
        this.camera = new OrthographicCamera();
        this.map = map;

        this.popupMessage = "To escape this world you \n must collect " + map.getHarvestQuota() +" crops";
        this.popupTimer = 7.0f; 
        this.popupColor = Color.RED; 
    }

    /**
     * Renders the HUD on the screen.
     * This uses a different OrthographicCamera so that the HUD is always fixed on
     * the screen.
     */
    public void render(float deltaTime) {
        // Render from the camera's perspective
        spriteBatch.setProjectionMatrix(camera.combined);
        // Start drawing
        spriteBatch.begin();


        
        // Draw the HUD elements
        if (bonusTimePopupTimer > 0) {
            bonusTimePopupTimer -= deltaTime;
        }
        if (bonusTimePopupTimer > 0f) {
            font.setColor(Color.YELLOW);
            font.draw(spriteBatch, "+30 seconds!", 270, Gdx.graphics.getHeight() - 40);
            font.setColor(Color.WHITE);
        }

        // other timers
        if (popupTimer > 0) {
            popupTimer -= deltaTime;
            
            font.setColor(popupColor);
            font.getData().setScale(2.5f);

            // by vibes
            font.draw(spriteBatch, popupMessage, 0, Gdx.graphics.getHeight() / 2f + 210, 
                      Gdx.graphics.getWidth(), Align.center, true);

            font.getData().setScale(1.0f);
            font.setColor(Color.WHITE); 
        }



        if (map.isQuotaReached() && map.isExitFound()) {
            font.setColor(popupColor);
            font.draw(spriteBatch,
                    "Crops harvested: " + Math.round(map.getPlantsHarvested()) + "/" + map.getHarvestQuota()
                            + " (Go to exit!)",
                    10, Gdx.graphics.getHeight() - 70);
        } else if (map.isQuotaReached()) {
            font.setColor(popupColor);
            font.draw(spriteBatch,
                    "Crops harvested: " + Math.round(map.getPlantsHarvested()) + "/" + map.getHarvestQuota()
                            + " (Find the exit!)",
                    10, Gdx.graphics.getHeight() - 70);
        } else {
            font.draw(spriteBatch,
                    "Crops harvested: " + Math.round(map.getPlantsHarvested()) + "/" + map.getHarvestQuota(),
                    10, Gdx.graphics.getHeight() - 70);
        }
        font.setColor(Color.WHITE);
        font.draw(spriteBatch, "Time Left: " + Math.round(map.getRemainingDaylight()), 10,
                Gdx.graphics.getHeight() - 40);
        font.draw(spriteBatch, "Press Esc to Pause!", 10, Gdx.graphics.getHeight() - 10);

        int currentX = 0;

        if (map.getPlayer().hasShovel()) {
            spriteBatch.draw(Textures.SHOVEL, currentX, Gdx.graphics.getHeight() - 140, 40, 40);
            currentX += 50;
        }
        if (map.getPlayer().hasScarecrow()) {
            spriteBatch.draw(Textures.SCARECROW, currentX, Gdx.graphics.getHeight() - 140, 40, 40);
            currentX += 50;
        }
        if (map.getPlayer().isCollectedSpeedBoost()) {
            spriteBatch.draw(Textures.SPEED_BOOST, currentX, Gdx.graphics.getHeight() - 140, 40, 40);
            currentX += 50;
        }

        spriteBatch.draw(Textures.CARROT_STAGES[0], currentX, Gdx.graphics.getHeight() - 140, 40, 40);
        // smaller font to put in the corner
        font.getData().setScale(0.7f);
        font.draw(spriteBatch, "x" + "inf", currentX + 20,
                Gdx.graphics.getHeight() - 140 + 15);
        font.getData().setScale(1.0f);
        currentX += 50;

        // Finish drawing
        spriteBatch.end();
    }

    /**
     * Triggers the "+30 seconds" popup for a short duration.
     */
    public void showBonusTimePopup() {
        bonusTimePopupTimer = POPUP_DURATION;
    }
    // Triggers the tool collection pop ups
    public void showPopup(String message, Color color) {
        this.popupMessage = message;
        this.popupColor = color;
        this.popupTimer = POPUP_DURATION;
    }
    /**
     * Resizes the HUD when the screen size changes.
     * This is called when the window is resized.
     * 
     * @param width  The new width of the screen.
     * @param height The new height of the screen.
     */
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

}
