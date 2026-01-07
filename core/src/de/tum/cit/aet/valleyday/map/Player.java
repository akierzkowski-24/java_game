package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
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

    /**
     * Total time elapsed since the game started. We use this for calculating the
     * player movement and animating it.
     */
    private float elapsedTime;

    /**
     * The Box2D hitbox of the player, used for position and collision detection.
     */
    private final Body hitbox;

    // Sets up the directions naming
    private final static int UP = 0, DOWN = 1, LEFT = 2, RIGHT = 3;
    private int currentDirection = 1;
    private int lastDirection = 1;

    // Sets up the timer for the time elapsed since a key has been pressed
    private float keyPressTimer;
    private boolean isRemovingDebris = false;
    private boolean isAKeyPressed = false;
    private boolean isShooing = false;

    public Player(World world, float x, float y) {
        this.hitbox = createHitbox(world, x, y);
    }

    /**
     * Creates a Box2D body for the player.
     * This is what the physics engine uses to move the player around and detect
     * collisions with other bodies.
     * 
     * @param world  The Box2D world to add the body to.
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
        // Now we need to give the body a shape so the physics engine knows how to
        // collide with it.
        // We'll use a circle shape for the player.
        CircleShape circle = new CircleShape();
        // Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);
        // Attach the shape to the body as a fixture.
        // Bodies can have multiple fixtures, but we only need one for the player.
        body.createFixture(circle, 1.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        circle.dispose();
        // Set the player as the user data of the body so we can look up the player from
        // the body later.
        body.setUserData(this);
        return body;
    }

    /**
     * Updates the player's movement based on keyboard input by modifying the
     * hitbox's linear velocity.
     * This instructs the physics engine how to move the player in the upcoming
     * frame.
     * 
     * @param frameTime the time elapsed since the last frame.
     */
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;

        // Reset velocity so we stop if no keys are pressed
        float xVelocity = 0;
        float yVelocity = 0;
        isAKeyPressed = false;
        isShooing = false;

        // Check for special action keys
        removeDebris(frameTime);
        shooing(frameTime);

        if (!isRemovingDebris) {

            // Handle vertical movement, up and down
            if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
                yVelocity = 2f;
                lastDirection = currentDirection = UP;
                isAKeyPressed = true;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
                yVelocity = -2f;
                lastDirection = currentDirection = DOWN;
                isAKeyPressed = true;
            }

            // Handle horizontal movement, left and right
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
                xVelocity = -2f;
                lastDirection = currentDirection = LEFT;
                isAKeyPressed = true;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
                xVelocity = 2f;
                lastDirection = currentDirection = RIGHT;
                isAKeyPressed = true;
            }

        }

        // Handles invalid input, character is standing in result
        if (xVelocity == 0 && yVelocity == 0) {
            currentDirection = lastDirection;
            if (!isRemovingDebris & !isShooing) {
                // reset the other parameters
                isAKeyPressed = false;
                this.elapsedTime = 0;
            }

        }

        this.hitbox.setLinearVelocity(xVelocity, yVelocity);

    }

    /**
     * Checks if the D key is held down to trigger the debris cleaning state.
     */
    public void removeDebris(float frameTime) {
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            isRemovingDebris = true;
            isAKeyPressed = true;
        } else {
            isRemovingDebris = false;
            // this.elapsedTime = 0;
        }
        /*
         * keyPressTimer += this.elapsedTime;
         * if (keyPressTimer > 1f){
         * return true;
         * }
         * }
         * else{
         * keyPressTimer = 0f;
         * }
         * return false;
         */

    }

    public void shooing(float frameTime) {
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            isShooing = true;
            isAKeyPressed = true;
        } else {
            isShooing = false;
            // this.elapsedTime = 0;
        }

    }

    /**
     * Decides which sprite to show based on what the player is doing.
     * Checks for debris removal first, then walking, then just standing.
     * 
     * @return the current frame of the correct animation
     */
    @Override
    public TextureRegion getCurrentAppearance() {

        // We check the direction the character is facing/last faced
        switch (currentDirection) {
            case UP:
                if (isRemovingDebris) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_UP.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    return Animations.CHARACTER_SHOOOING_UP.getKeyFrame(this.elapsedTime, true);

                } else if (isAKeyPressed) {
                    return Animations.CHARACTER_WALK_UP.getKeyFrame(this.elapsedTime, true);
                }
                // Just stay on the standing frame if nothing is happening
                return Animations.CHARACTER_STANDING_UP.getKeyFrame(this.elapsedTime, false);

            case DOWN:
                if (isRemovingDebris) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_DOWN.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    return Animations.CHARACTER_SHOOOING_DOWN.getKeyFrame(this.elapsedTime, true);
                } else if (isAKeyPressed && !isRemovingDebris) {
                    return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_DOWN.getKeyFrame(this.elapsedTime, false);
            case LEFT:
                if (isRemovingDebris) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_LEFT.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    return Animations.CHARACTER_SHOOOING_LEFT.getKeyFrame(this.elapsedTime, true);
                } else if (isAKeyPressed && !isRemovingDebris) {
                    return Animations.CHARACTER_WALK_LEFT.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_LEFT.getKeyFrame(this.elapsedTime, false);
            case RIGHT:
                if (isRemovingDebris) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_RIGHT.getKeyFrame(this.elapsedTime, false);

                } else if (isShooing) {
                    return Animations.CHARACTER_SHOOOING_RIGHT.getKeyFrame(this.elapsedTime, true);
                } else if (isAKeyPressed && !isRemovingDebris) {
                    return Animations.CHARACTER_WALK_RIGHT.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_RIGHT.getKeyFrame(this.elapsedTime, false);
            default:
                // Default to looking down if something goes wrong with the direction
                return Animations.CHARACTER_STANDING_DOWN.getKeyFrame(this.elapsedTime, false);
        }

    }

    @Override
    public float getX() {
        // The x-coordinate of the player is the x-coordinate of the hitbox (this can
        // change every frame).
        return hitbox.getPosition().x;
    }

    @Override
    public float getY() {
        // The y-coordinate of the player is the y-coordinate of the hitbox (this can
        // change every frame).
        return hitbox.getPosition().y;
    }
}
