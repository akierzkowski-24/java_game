package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.map.Interactions;
import de.tum.cit.aet.valleyday.map.animals.Animal;
import de.tum.cit.aet.valleyday.map.animals.Snail;
import de.tum.cit.aet.valleyday.map.elementOfMap.Exit;
import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Fertilizer;
import de.tum.cit.aet.valleyday.map.item.Scarecrow;
import de.tum.cit.aet.valleyday.map.item.Shovel;
import de.tum.cit.aet.valleyday.map.item.Soil;
import de.tum.cit.aet.valleyday.map.item.SpeedBoost;
import de.tum.cit.aet.valleyday.map.item.BonusTime;
import de.tum.cit.aet.valleyday.map.item.WateringCan;
import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * The GameScreen class is responsible for rendering the gameplay screen.
 * It handles the game logic and rendering of the game elements.
 */
public class GameScreen implements Screen {

    /**
     * The size of a grid cell in pixels.
     * This allows us to think of coordinates in terms of square grid tiles
     * (e.g. x=1, y=1 is the bottom left corner of the map)
     * rather than absolute pixel coordinates.
     */
    public static final int TILE_SIZE_PX = 16;

    /**
     * The scale of the game.
     * This is used to make everything in the game look bigger or smaller.
     */
    public static final int SCALE = 4;

    private final ValleyDayGame game;
    private final SpriteBatch spriteBatch;
    private final GameMap map;
    private final Hud hud;
    private final OrthographicCamera mapCamera;

    /**
     * Constructor for GameScreen. Sets up the camera and font.
     *
     * @param game The main game class, used to access global resources and methods.
     */
    public GameScreen(ValleyDayGame game) {
        this.game = game;
        this.spriteBatch = game.getSpriteBatch();
        this.map = game.getMap();
        this.hud = new Hud(spriteBatch, game.getSkin().getFont("font"),map);
        // Create and configure the camera for the game view
        this.mapCamera = new OrthographicCamera();
        this.mapCamera.setToOrtho(false);
    }

    /**
     * The render method is called every frame to render the game.
     * 
     * @param deltaTime The time in seconds since the last render.
     */
    @Override
    public void render(float deltaTime) {
        // Check for escape key press to go back to the menu
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setPaused(true);
            game.goToMenu();
        }

        // Clear the previous frame from the screen, or else the picture smears
        ScreenUtils.clear(Color.BLACK);

        // Cap frame time to 250ms to prevent spiral of death
        float frameTime = Math.min(deltaTime, 0.250f);

        // Update the map state(if the game is not paused)
        if (!game.isPaused()) {
            if (map.getRemainingDaylight() <= 0 || map.getPlayer().isAlreadyOutOfBounds()){ 
                game.goToGameOver();
            }
            Interactions.update(map, frameTime, hud);
            map.tick(frameTime);

        }
        // Player is sent to a victory screen, if the requirements are satisfied
        if (!game.isPaused() && map.getPlantsHarvested() >= map.getHarvestQuota() && map.isPlayerOnFreeExitTile()) {
            game.goToVictory();   
        }

        // Update the camera
        if (map.getPlayer().hasEncounteredAnimal() == false) {
            updateCamera();
        }

        // Render the map on the screen
        renderMap();

        if (map.getPlayer().collectedBonusTime()) {
            hud.showBonusTimePopup();
            map.getPlayer().setCollectedBonusTime(false);
        }

        // Render the HUD on the screen
        hud.render(deltaTime);

    }

    /**
     * Updates the camera to match the current state of the game.
     * Currently, this just centers the camera at the origin.
     */
    private void updateCamera() {
         /** Camera is now following player's position 
          * and is centering on the tile
          */
        mapCamera.setToOrtho(false);
        mapCamera.position.x = (map.getPlayer().getX() + 0.5f) * TILE_SIZE_PX * SCALE;
        mapCamera.position.y = (map.getPlayer().getY() + 0.5f )* TILE_SIZE_PX * SCALE;
        mapCamera.update();
    }

    private void renderMap() {
        // This configures the spriteBatch to use the camera's perspective when
        // rendering
        spriteBatch.setProjectionMatrix(mapCamera.combined);

        // Start drawing
        spriteBatch.begin();

        // Render everything in the map here, in order from lowest to highest (later
        // things appear on top)
        // You may want to add a method to GameMap to return all the drawables in the
        // correct order
        for (Soil soil : map.getSoil()) {
            draw(spriteBatch, soil);

        }
        for (int x = 0; x < map.getPathTiles().length; x++) {
            for (int y = 0; y < map.getPathTiles()[0].length; y++) {
                if (map.getPathTiles()[x][y] != null) {
                    draw(spriteBatch, map.getPathTiles()[x][y]);
                }
            }
        }

        /**
         * goes over each array of the map range and checks whether our saved coordinate
         * is
         * not null(meaning there should be debris/fence), if so draws it
         */
        for (int x = 0; x < map.getDebrisTiles().length; x++) {
            for (int y = 0; y < map.getDebrisTiles()[0].length; y++) {
                if (map.getDebrisTiles()[x][y] != null) {
                    draw(spriteBatch, map.getDebrisTiles()[x][y]);
                }
                if (map.getFenceTiles()[x][y] != null) {
                    draw(spriteBatch, map.getFenceTiles()[x][y]);
                }
                if (map.getRockTiles()[x][y] != null) {
                    draw(spriteBatch, map.getRockTiles()[x][y]);
                }
            }
        }

        // render newly discovered tools
        for (Fertilizer fertilizer : map.getFertilizers()) {
            draw(spriteBatch, fertilizer);
        }
        for (WateringCan wateringCan : map.getWateringCans()) {
            draw(spriteBatch, wateringCan);
        }
        for (Shovel shovel : map.getShovels()) {
            draw(spriteBatch, shovel);
        }
                
        for (Exit exit : map.getExits()) {
            draw(spriteBatch, exit, 0.5f);
        }
        for (Crop crop : map.getCrops()) {
            draw(spriteBatch, crop);
        }
        for (BonusTime bonusTime : map.getBonusTimes()) {
            draw(spriteBatch, bonusTime);
        }
        for (SpeedBoost speedBoost : map.getSpeedBoosts()) {
            draw(spriteBatch, speedBoost);
        }
        for (Scarecrow scarecrow : map.getScarecrows()){
            if (scarecrow.isVisible()){
                draw(spriteBatch, scarecrow);
            }
        }


        //(spriteBatch, map.getExit(), 0.5f);
        if (map.getEntrance() != null) {
            draw(spriteBatch, map.getEntrance());
        }
        draw(spriteBatch, map.getChest());
        draw(spriteBatch, map.getPlayer());
        
        // Draws the snail scaled down
        for (Animal animal : map.getAnimals()){
            if (animal instanceof Snail){
                draw(spriteBatch, animal, 0.50f);
            }
            else{
                draw(spriteBatch, animal);
            }
        } 
       
        // Finish drawing, i.e. send the drawn items to the graphics card
        spriteBatch.end();
    }

    /**
     * Draws this object on the screen.
     * The texture will be scaled by the game scale and the tile size.
     * This should only be called between spriteBatch.begin() and spriteBatch.end(),
     * e.g. in the renderMap() method.
     * 
     * @param spriteBatch The SpriteBatch to draw with.
     * @param drawable The drawable object to render.
     */
    private static void draw(SpriteBatch spriteBatch, Drawable drawable){
        draw(spriteBatch, drawable, 1.0f);
    }
    private static void draw(SpriteBatch spriteBatch, Drawable drawable, float scale) {
        TextureRegion texture = drawable.getCurrentAppearance();
        // Drawable coordinates are in tiles, so we need to scale them to pixels
        float x = drawable.getX() * TILE_SIZE_PX * SCALE;
        float y = drawable.getY() * TILE_SIZE_PX * SCALE;
        // Additionally scale everything by the game scale
        float width = texture.getRegionWidth() * SCALE * scale;
        float height = texture.getRegionHeight() * SCALE * scale;

        // centering cause it looked awkward
        if (scale != 1.0f) {
            float fullTileSize = TILE_SIZE_PX * SCALE;
            x += (fullTileSize - width) / 2;
            y += (fullTileSize - height) / 2;
        }

        spriteBatch.draw(texture, x, y, width, height);
    }

    /**
     * Called when the window is resized.
     * This is where the camera is updated to match the new window size.
     * 
     * @param width  The new window width.
     * @param height The new window height.
     */
    @Override
    public void resize(int width, int height) {
        mapCamera.viewportWidth = width;
        mapCamera.viewportHeight = height;
        mapCamera.update();

        hud.resize(width, height);
    }

    // Unused methods from the Screen interface
    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void show() {

    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
    }

}
