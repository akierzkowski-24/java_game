package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.loading.Position;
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
    private final int UP = 3, DOWN = 1, LEFT = 4, RIGHT = 2;
    private int facingDirection = 1;

    // State checkers
    private boolean isRemovingDebris = false;
    private float debrisTimer = 0f;
    private static final float DEBRIS_REMOVAL_TIME = 1.0f;
    // shoo delay thing, prevents also the short flicekrs
    private static final float SHOO_COOLDOWN_DELAY = 1.5f;
    private static final float MIN_SHOO_DURATION = 0.3f;
    private float currentShooDuration = 0f;
    private float shooCooldown = 0f;
    private boolean isAKeyPressed = false;
    private boolean isShooing = false;
    private boolean isWalking = false;
    private boolean isHarvesting = false;
    private boolean hasShovel = false;
    private boolean collectedWateringCan = false;
    private boolean collectedFertilizer = false;
    private boolean collectedBonusTime = false;
    private boolean collectedSpeedBoost = false;
    private boolean encounteredAnimal = false;
    private boolean isAlreadyOutOfBounds = false;
    private boolean hasScarecrow = false;
    private float encounteredAnimalTimer = 0f;
    private Body body;


    /**
     * Creates the player at the given start position and spawns its Box2D hitbox.
     *
     * @param world Box2D world the player exists in
     * @param x     starting x position (tile coords)
     * @param y     starting y position (tile coords)
     */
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
        this.body = world.createBody(bodyDef);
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
        Vector2 velocity = new Vector2(0, 0);
        isAKeyPressed = false;
        isShooing = false;
        isWalking = false;
        isHarvesting = false;

        // Check Inputs
        handleInput(velocity, frameTime);

        // Physics
        this.hitbox.setLinearVelocity(velocity);

        // Reset timer if standing still and not performing actions
        if (velocity.isZero() && !isRemovingDebris && !isShooing && !isHarvesting) {
            this.elapsedTime = 0;
        }

    }

    /**
     * handles keyboard input and sets velocity
     * checks for direction keys and action keys
     * 
     * @param velocity  vector to modify
     * @param frameTime time passed
     */
    public void handleInput(Vector2 velocity, float frameTime) {

        // not allowed to do anything after encounter
        if (encounteredAnimal) {
            velocity.x = -3f;
            for (Fixture fixture : body.getFixtureList()) {
                fixture.setSensor(true);
            }
            //encounteredAnimalTimer += frameTime;
            
            return;
        }

        // Skips the functions and checks if a key has been pressed
        isHarvesting = Gdx.input.isKeyPressed(Input.Keys.A);
        shooing(frameTime);

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            debrisTimer += frameTime;
            if (hasShovel) {
                // maybe adding twice equals in half a sec
                debrisTimer += frameTime;
            }
            if (debrisTimer >= DEBRIS_REMOVAL_TIME) {
                isRemovingDebris = true;
                debrisTimer = 0f;
            }
        } else {
            debrisTimer = 0f;
            isRemovingDebris = false;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D) || isHarvesting) {
            velocity.set(0, 0);
            isWalking = false;
            return; // ignoring arrow keys
        }

        // Handle vertical movement, up and down
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            if (collectedSpeedBoost) {
                velocity.y = 3f;
            } else {
                velocity.y = 2f;

            }
            facingDirection = UP;
            isAKeyPressed = true;
            isWalking = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            if (collectedSpeedBoost) {
                velocity.y = -3f;
            } else {
                velocity.y = -2f;

            }
            facingDirection = DOWN;
            isAKeyPressed = true;
            isWalking = true;
        }

        // Handle horizontal movement, left and right
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            if (collectedSpeedBoost) {
                velocity.x = -3f;
            } else {
                velocity.x = -2f;

            }
            facingDirection = LEFT;
            isAKeyPressed = true;
            isWalking = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            if (collectedSpeedBoost) {
                velocity.x = 3f;
            } else {
                velocity.x = 2f;

            }
            facingDirection = RIGHT;
            isAKeyPressed = true;
            isWalking = true;
        }

    }

    /**
     * Handles shooing, prevents short shooes and makes sure the player can't spam
     * it
     * 
     * @param frameTime time passed
     */
    public void shooing(float frameTime) {
        if (shooCooldown > 0) {
            shooCooldown -= frameTime;
        }

        boolean wantsToShoo = Gdx.input.isKeyPressed(Input.Keys.S);
        if (currentShooDuration > 0) {
            currentShooDuration += frameTime;
            isShooing = true;

            if (!wantsToShoo && currentShooDuration > MIN_SHOO_DURATION) {
                currentShooDuration = 0f;
                shooCooldown = SHOO_COOLDOWN_DELAY;
                isShooing = false;
            }
        } else {
            if (wantsToShoo && shooCooldown <= 0) {
                currentShooDuration += frameTime;
                isShooing = true;
            }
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
        boolean isInteracting = Gdx.input.isKeyPressed(Input.Keys.D);

        if (encounteredAnimal) {
            return Animations.CHARACTER_SHOOOING_LEFT.getKeyFrame(this.elapsedTime, true);
        }
        // We check the direction the character is facing/last faced
        switch (facingDirection) {

            case UP:
                if (isInteracting) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_UP.getKeyFrame(this.elapsedTime, false);
                } else if (isHarvesting) {
                    return Animations.CHARACTER_CONTEXT_ACTION_UP.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    if (isWalking) {
                        return Animations.CHARACTER_SHOOOING_UP.getKeyFrame(this.elapsedTime, true);
                    } else {
                        return Animations.CHARACTER_SHOOOING_AND_STANDING_UP.getKeyFrame(this.elapsedTime, false);
                    }

                } else if (isAKeyPressed) {
                    return Animations.CHARACTER_WALK_UP.getKeyFrame(this.elapsedTime, true);
                }
                // Just stay on the standing frame if nothing is happening
                return Animations.CHARACTER_STANDING_UP.getKeyFrame(this.elapsedTime, false);

            case DOWN:
                if (isInteracting) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_DOWN.getKeyFrame(this.elapsedTime, false);
                } else if (isHarvesting) {
                    return Animations.CHARACTER_CONTEXT_ACTION_DOWN.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    if (isWalking) {
                        return Animations.CHARACTER_SHOOOING_DOWN.getKeyFrame(this.elapsedTime, true);
                    } else {
                        return Animations.CHARACTER_SHOOOING_AND_STANDING_DOWN.getKeyFrame(this.elapsedTime, false);
                    }
                } else if (isAKeyPressed && !isRemovingDebris) {
                    return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_DOWN.getKeyFrame(this.elapsedTime, false);
            case LEFT:
                if (isInteracting) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_LEFT.getKeyFrame(this.elapsedTime, false);
                } else if (isHarvesting) {
                    return Animations.CHARACTER_CONTEXT_ACTION_LEFT.getKeyFrame(this.elapsedTime, false);

                } else if (isShooing) {
                    if (isWalking) {
                        return Animations.CHARACTER_SHOOOING_LEFT.getKeyFrame(this.elapsedTime, true);
                    } else {
                        return Animations.CHARACTER_SHOOOING_AND_STANDING_LEFT.getKeyFrame(this.elapsedTime, false);
                    }
                } else if (isAKeyPressed) {
                    return Animations.CHARACTER_WALK_LEFT.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_LEFT.getKeyFrame(this.elapsedTime, false);
            case RIGHT:
                if (isInteracting) {
                    return Animations.CHARACTER_REMOVING_DEBRIS_RIGHT.getKeyFrame(this.elapsedTime, false);

                } else if (isHarvesting) {
                    return Animations.CHARACTER_CONTEXT_ACTION_RIGHT.getKeyFrame(this.elapsedTime, false);
                } else if (isShooing) {
                    if (isWalking) {
                        return Animations.CHARACTER_SHOOOING_RIGHT.getKeyFrame(this.elapsedTime, true);
                    } else {
                        return Animations.CHARACTER_SHOOOING_AND_STANDING_RIGHT.getKeyFrame(this.elapsedTime, false);
                    }
                } else if (isAKeyPressed) {
                    return Animations.CHARACTER_WALK_RIGHT.getKeyFrame(this.elapsedTime, true);
                }
                return Animations.CHARACTER_STANDING_RIGHT.getKeyFrame(this.elapsedTime, false);
            default:
                // Default to looking down if something goes wrong with the direction
                return Animations.CHARACTER_STANDING_DOWN.getKeyFrame(this.elapsedTime, false);
        }

    }

    /**
     * calculates the position of the tile in front of the player
     * used for context actions like harvesting
     * 
     * @return position object
     */
    public Position facingTile() {
        // added rounding due to wrong approximations before
        int currentX = Math.round(this.getX());
        int currentY = Math.round(this.getY());

        switch (facingDirection) {
            case UP:
                return new Position(currentX, currentY + 1);
            case DOWN:
                return new Position(currentX, currentY - 1);
            case LEFT:
                return new Position(currentX - 1, currentY);
            case RIGHT:
                return new Position(currentX + 1, currentY);
            default:
                return new Position(currentX, currentY);

        }
    }

    /**
     * gets the current tile coordinates of the player
     * 
     * @return position object
     */
    public Position currentPosition() {
        return new Position(Math.round(getX()), Math.round(getY()));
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

    public int getFacingDirection() {
        return facingDirection;
    }

    public boolean isShooing() {
        return isShooing;
    }

    public int getUP() {
        return UP;
    }

    public int getDOWN() {
        return DOWN;
    }

    public int getLEFT() {
        return LEFT;
    }

    public int getRIGHT() {
        return RIGHT;
    }

    public boolean isRemovingDebris() {
        return isRemovingDebris;
    }

    public boolean hasShovel() {
        return hasShovel;
    }

    public void hasShovel(boolean hasShovel) {
        this.hasShovel = hasShovel;
    }

    public boolean collectedWateringCan() {
        return collectedWateringCan;
    }

    public void setCollectedWateringCan(boolean collectedWateringCan) {
        this.collectedWateringCan = collectedWateringCan;
    }

    public boolean collectedFertilizer() {
        return collectedFertilizer;
    }

    public void setCollectedFertilizer(boolean collectedFertilizer) {
        this.collectedFertilizer = collectedFertilizer;
    }

    public boolean hasEncounteredAnimal() {
        return encounteredAnimal;
    }

    public void setEncounteredAnimal(boolean encounteredAnimal) {
        this.encounteredAnimal = encounteredAnimal;
    }

    public boolean isHarvesting() {
        return isHarvesting;
    }

    public void setHarvesting(boolean isHarvesting) {
        this.isHarvesting = isHarvesting;
    }

    public float getEncounteredAnimalTimer() {
        return encounteredAnimalTimer;
    }

    public boolean collectedBonusTime() {
        return collectedBonusTime;
    }

    public void setCollectedBonusTime(boolean collectedBonusTime) {
        this.collectedBonusTime = collectedBonusTime;
    }

    public boolean isCollectedSpeedBoost() {
        return collectedSpeedBoost;
    }

    public void setCollectedSpeedBoost(boolean collectedSpeedBoost) {
        this.collectedSpeedBoost = collectedSpeedBoost;
    }

    public boolean hasScarecrow() {
        return hasScarecrow;
    }

    public void setHasScarecrow(boolean hasScarecrow) {
        this.hasScarecrow = hasScarecrow;
    }

    public boolean isAlreadyOutOfBounds() {
        return isAlreadyOutOfBounds;
    }

    public void setAlreadyOutOfBounds(boolean isAlreadyOutOfBounds) {
        this.isAlreadyOutOfBounds = isAlreadyOutOfBounds;
    }

    public boolean isEncounteredAnimal() {
        return encounteredAnimal;
    }
    
    

}
