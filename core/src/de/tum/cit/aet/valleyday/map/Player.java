package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;
import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Drawable;


/**
 * Represents the player character in the game.
 * The player has a hitbox, so it can collide with other objects in the game.
 */
public class Player implements Drawable {
    
    /** Total time elapsed since the game started. We use this for calculating the player movement and animating it. */
    private float elapsedTime;
    
    /** The Box2D hitbox of the player, used for position and collision detection. */
    private final Body hitbox;

    // Sets up the directions naming
    private final static int UP = 0, DOWN = 1, LEFT = 2, RIGHT = 3;
    private int currentDirection;
    
    
    public Player(World world, float x, float y) {
        this.hitbox = createHitbox(world, x, y);
    }
    
    /**
     * Creates a Box2D body for the player.
     * This is what the physics engine uses to move the player around and detect collisions with other bodies.
     * @param world The Box2D world to add the body to.
     * @param startX The initial X position.
     * @param startY The initial Y position.
     * @return The created body.
     */
    private Body createHitbox(World world, float startX, float startY) {
        // BodyDef is like a blueprint for the movement properties of the body.
        BodyDef bodyDef = new BodyDef();
        // Dynamic bodies are affected by forces and collisions.
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        // Set the initial position of the body.
        bodyDef.position.set(startX, startY);
        // Create the body in the world using the body definition.
        Body body = world.createBody(bodyDef);
        // Now we need to give the body a shape so the physics engine knows how to collide with it.
        // We'll use a circle shape for the player.
        CircleShape circle = new CircleShape();
        // Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);
        // Attach the shape to the body as a fixture.
        // Bodies can have multiple fixtures, but we only need one for the player.
        body.createFixture(circle, 1.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        circle.dispose();
        // Set the player as the user data of the body so we can look up the player from the body later.
        body.setUserData(this);
        return body;
    }
    
    /**
     * Updates the player's movement based on keyboard input by modifying the hitbox's linear velocity.
     * This instructs the physics engine how to move the player in the upcoming frame. 
     * @param frameTime the time elapsed since the last frame.
     */
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        
        //Set the base values (not moving)
        float xVelocity = 0;
        float yVelocity = 0;
        // Handle vertical movement: Up Arrow (19) and Down Arrow (20)
        if (Gdx.input.isKeyPressed(19)){
            yVelocity = 2f;
            currentDirection = UP;
        }
        if (Gdx.input.isKeyPressed(20)) {
            yVelocity = -2f;
            currentDirection = DOWN;
        }

        // Handle horizontal movement: Left Arrow (21) and Right Arrow (22)
        if (Gdx.input.isKeyPressed(21)) {
            xVelocity = -2f;
            currentDirection = LEFT;
        }
        if (Gdx.input.isKeyPressed(22)) {
            xVelocity = 2f;
            currentDirection = RIGHT;
        }

        // Handles invalid input, character is standing in result
        if(xVelocity == 0 && yVelocity == 0){
            currentDirection = -1;
        }
        
        this.hitbox.setLinearVelocity(xVelocity, yVelocity);
        
    }
    
    @Override
    public TextureRegion getCurrentAppearance() {
        // Get the frame of the walk down animation that corresponds to the current time.
        switch (currentDirection) {
            case UP:
                return Animations.CHARACTER_WALK_UP.getKeyFrame(this.elapsedTime, true);                
            case DOWN: 
                return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
            case LEFT:
                return Animations.CHARACTER_WALK_LEFT.getKeyFrame(this.elapsedTime, true);
            case RIGHT:
                return Animations.CHARACTER_WALK_RIGHT.getKeyFrame(this.elapsedTime, true);        
            default:
                return Animations.CHARACTER_STANDING.getKeyFrame(this.elapsedTime, true);
        }
        
    }
    
    @Override
    public float getX() {
        // The x-coordinate of the player is the x-coordinate of the hitbox (this can change every frame).
        return hitbox.getPosition().x;
    }
    
    @Override
    public float getY() {
        // The y-coordinate of the player is the y-coordinate of the hitbox (this can change every frame).
        return hitbox.getPosition().y;
    }
}
