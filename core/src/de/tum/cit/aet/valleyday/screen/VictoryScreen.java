package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.audio.MusicTrack;
import de.tum.cit.aet.valleyday.audio.SoundEffect;

/**
 * The Victory class is responsible for displaying the Victory screen of the game.
 * It extends the LibGDX Screen class and sets up the UI components.
 */
public class VictoryScreen implements Screen {

    private final Stage stage;

    /**
     * Constructor for VictoryScreen. Sets up the camera, viewport, stage, and UI elements.
     *
     * @param game The main game class, used to access global resources and methods.
     */
    public VictoryScreen(ValleyDayGame game) {

        MusicTrack.CHILLBGMUSIC.stop();
        SoundEffect.WON_GAME.play();
        var camera = new OrthographicCamera();
        camera.zoom = 1.5f; // Set camera zoom for a closer view

        Viewport viewport = new ScreenViewport(camera); // Create a viewport with the camera
        stage = new Stage(viewport, game.getSpriteBatch()); // Create a stage for UI elements

        Table table = new Table(); // Create a table for layout
        table.setFillParent(true); // Make the table fill the stage
        stage.addActor(table); // Add the table to the stage
        
        // Add a label as a title
        table.add(new Label("Congratulations! You won!", game.getSkin(), "title")).padBottom(80).row();

        // scoring system
        var map = game.getMap();

        int crops = (int) map.getPlantsHarvested();
        int timeLeft = (int) map.getRemainingDaylight();
        int totalScore = (crops * 100) + (timeLeft * 10);

        // Display the score details
        Label scoreLabel = new Label("Final Score: " + totalScore, game.getSkin());
        scoreLabel.setFontScale(2.0f);
        table.add(scoreLabel).padBottom(30).row();

        TextButton backToMenuButton = new TextButton("Back to Menu", game.getSkin());  
        TextButton exitGameButton = new TextButton("Exit Game", game.getSkin());

        Table buttons = new Table(); 
        buttons.add(backToMenuButton).width(300);
        buttons.add(exitGameButton).width(300);

        table.add(buttons);

         // exits the app
        exitGameButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Gdx.app.exit();
            }
        });

        // sends the user to files to choose a .properties map file to load
        backToMenuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
               game.goToMenu();
            }
        });
    }



    

    
    /**
     * The render method is called every frame to render the victory screen.
     * It clears the screen and draws the stage.
     * @param deltaTime The time in seconds since the last render.
     */
    @Override
    public void render(float deltaTime) {
        float frameTime = Math.min(deltaTime, 0.250f); // Cap frame time to 250ms to prevent spiral of death        ScreenUtils.clear(Color.BLACK);
        ScreenUtils.clear(Color.BLACK);
        stage.act(frameTime); // Update the stage
        stage.draw(); // Draw the stage
    }
    
    /**
     * Resize the stage when the screen is resized.
     * @param width The new width of the screen.
     * @param height The new height of the screen.
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true); // Update the stage viewport on resize
    }

    @Override
    public void dispose() {
        // Dispose of the stage when screen is disposed
        stage.dispose();
    }

    @Override
    public void show() {
        // Set the input processor so the stage can receive input events
        Gdx.input.setInputProcessor(stage);
    }

    // The following methods are part of the Screen interface but are not used in this screen.
    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }
}
