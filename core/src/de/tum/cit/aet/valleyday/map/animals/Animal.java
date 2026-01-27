package de.tum.cit.aet.valleyday.map.animals;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.audio.SoundEffect;
import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Scarecrow;
import de.tum.cit.aet.valleyday.map.loading.Position;

/**
 * Base class for all wildlife visitors.
 * Handles: movement (random + chasing), smooth sliding, shooing, crop stealing,
 * and basic Box2D hitbox logic.
 */
public abstract class Animal implements Drawable {
    // coordinates for the physical location of the animal
    private int gridX;
    private int gridY;

    // Visual Coordinates (float bcs it slides now)
    private float visualX;
    private float visualY;

    // movement variables
    private boolean isMoving = false;
    private float moveTimer = 0f;
    private float moveDuration = 0.5f;
    private float startX, startY;
    private float targetX, targetY;

    public float elapsedTime;
    public float animationTime; 
    Player player;
    // checks if the animal is alive
    private boolean isAlive;
    private int goDirection = 0;
    protected Body hitbox;

    /**
     * Creates an animal at the given tile coordinates and links it to the player (for chasing/shooing).
     *
     * @param world  the Box2D world where the hitbox should exist
     * @param x      starting tile x
     * @param y      starting tile y
     * @param player the player to react to (chase + shoo checks)
     */
    public Animal(World world, int x, int y, Player player) {
        this.gridX = x;
        this.gridY = y;
        this.visualX = x;
        this.visualY = y;

        this.player = player;
        isAlive = true;
        this.hitbox = createHitbox(world, x, y);
    }

    /**
     * Builds the Box2D hitbox used for collision / encounter detection.
     *
     * @param world  the physics world
     * @param startX initial x position
     * @param startY initial y position
     * @return the created body
     */
    // Hitbox creator for the animal
    private Body createHitbox(World world, float startX, float startY) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;

        Body body = world.createBody(bodyDef);

        CircleShape circle = new CircleShape();
        circle.setRadius(0.48f);
        body.createFixture(circle, 1.0f);
        circle.dispose();

        body.setUserData(this);
        return body;
    }

    /**
     * Starts a smooth move from current visual position to the next tile.
     * Also updates the logical grid position immediately (so pathfinding stays consistent).
     *
     * @param nextX tile x to move to
     * @param nextY tile y to move to
     */
    // the smoothed movement function
    protected void startMove(int nextX, int nextY) {
        this.startX = this.visualX;
        this.startY = this.visualY;
        this.targetX = nextX;
        this.targetY = nextY;

        // the "next" tile location
        this.gridX = nextX;
        this.gridY = nextY;

        this.isMoving = true;
        this.moveTimer = 0f;

        // if the position is reached (logically)
        if (getCurrentPosition().equals(player.currentPosition())) {
            player.setEncounteredAnimal(true);
        }
    }

    /**
     * Generates a random int between 0-3 and moves in one of the directions
     * checks if it's possilbe to move there
     */
    public void moveRandomDirection(GameMap map) {
        // Try up to 4 times to find a valid direction
        for (int tries = 0; tries < 4; tries++) {
            int direction = (int) (Math.random() * 4);
            int nextX = gridX;
            int nextY = gridY;

            switch (direction) {
                // Right
                case 0:
                    nextX++;
                    break;
                // Left
                case 1:
                    nextX--;
                    break;
                // Up
                case 2:
                    nextY++;
                    break;
                // Down
                case 3:
                    nextY--;
                    break;
            }

            if (!map.isTileBlocked(nextX, nextY, this) && !isScaredOfTile(nextX, nextY, map)) {
                startMove(nextX, nextY);
                return;
            }
        }
    }

    /**
     * Tries to path towards the closest mature crop.
     * If none exist, it just walks randomly.
     *
     * @param map the game map to read crops + collisions from
     */
    public void moveTowardsMatureCrop(GameMap map) {
        Crop nearestCrop = null;
        float minDisntance = Float.MAX_VALUE;

        for (Crop crop : map.getCrops()) {
            if (crop.getCropStage() == 2) {
                if (isScaredOfTile(crop.getX(), crop.getY(), map)){
                    // skips the current animal
                    continue;
                }

                float currentDistance = Math.abs(this.gridX - crop.getX()) + Math.abs(this.gridY - crop.getY());
                if (currentDistance < minDisntance) {
                    minDisntance = currentDistance;
                    nearestCrop = crop;
                }
            }
        }
        if (nearestCrop == null) {
            moveRandomDirection(map);
            return;
        }

        int targetX = (int) nearestCrop.getX();
        int targetY = (int) nearestCrop.getY();

        float x_distance = targetX - gridX;
        float y_distance = targetY - gridY;

        int nextX = gridX;
        int nextY = gridY;

        // Logic to determine desired next tile
        if (Math.abs(x_distance) > Math.abs(y_distance)) {
            if (x_distance > 0)
                nextX++;
            else
                nextX--;
        } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
            if (y_distance > 0)
                nextY++;
            else
                nextY--;
        } else {
            // Equal distance, pick random axis
            if (Math.random() < 0.5) {
                if (x_distance > 0)
                    nextX++;
                else
                    nextX--;
            } else {
                if (y_distance > 0)
                    nextY++;
                else
                    nextY--;
            }
        }

        // Check if the desired tile is valid
        if (nextX != gridX || nextY != gridY) {
            if (!map.isTileBlocked(nextX, nextY, this) && !isScaredOfTile(nextX, nextY, map)) {
                startMove(nextX, nextY);
                return;
            } else {
                moveTowardsPlayer(map);
            }
        }

    }

    /**
     * Moves in the direction of the player, moves towards x or y direction
     * depending on which is larger differece in absolute values
     * also checks if there is a fence or another animal at the
     * tile it plans to move to, if so does not go there
     */
    public void moveTowardsPlayer(GameMap map) {
        int playerX = player.currentPosition().getX();
        int playerY = player.currentPosition().getY();

        float x_distance = playerX - gridX;
        float y_distance = playerY - gridY;

        int nextX = gridX;
        int nextY = gridY;

        // Logic to determine desired next tile
        if (Math.abs(x_distance) > Math.abs(y_distance)) {
            if (x_distance > 0)
                nextX++;
            else
                nextX--;
        } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
            if (y_distance > 0)
                nextY++;
            else
                nextY--;
        } else {
            // Equal distance, pick random axis
            if (Math.random() < 0.5) {
                if (x_distance > 0)
                    nextX++;
                else
                    nextX--;
            } else {
                if (y_distance > 0)
                    nextY++;
                else
                    nextY--;
            }
        }

        // Check if the desired tile is valid
        if (nextX != gridX || nextY != gridY) {
            if (!map.isTileBlocked(nextX, nextY, this) && !isScaredOfTile(nextX, nextY, map)) {
                startMove(nextX, nextY);
                return;
            } else {
                moveRandomDirection(map);
            }
        }
    }

    /**
     * If the animal steps onto a crop tile, it deletes that crop from the map.
     * (Also plays the stolen sound.)
     *
     * @param map the current game map
     */
    /*
     * if animal touches the crop,
     * the crop gets destroyed
     */
    public void animalDestroyCrop(GameMap map) {
        if (!isAlive || goDirection != 0) {
            return;
        }
        for (Crop crop : map.getCrops()) {
            if (gridX == crop.getX() && gridY == crop.getY()) {
                System.out.println("animal destroyed a crop");
                map.getCrops().remove(crop);
                SoundEffect.CROP_STOLEN.play();
                break;
            }
        }
    }

    /**
     * Main update loop for animals.
     * Handles smooth movement interpolation, frightened running, and normal decisions.
     *
     * @param frameTime time passed since last frame (seconds)
     * @param map       the current game map
     */
    public void tick(float frameTime, GameMap map) {
        this.animationTime += frameTime;

        if (isMoving) {
            moveTimer += frameTime;
            /*
             * Linear interpolation (lerp) principle, where alpha is like a progress
             * bar that shouldnt exceed 1 even if something happens
             * (it would brake the visualX and Y)
             */
            
            float alpha = Math.min(1.0f, moveTimer / moveDuration);
            if (alpha >= 1.0f) {
                isMoving = false;
                this.visualX = this.gridX;
                this.visualY = this.gridY;

                if (goDirection != 0) {
                    // roundabout way of getting width and height of the map
                    if (gridX < 0 || gridY < 0 || gridX >= map.getDebrisTiles().length
                            || gridY >= map.getDebrisTiles()[0].length) {
                        this.setAlive(false);                        
                        this.destroyBody(map.getWorld());
                        return;
                    }
                }

                // we could despawn the animal if its far enough here
                // map.getAnimals().remove(this);
            }

            this.visualX = startX + (targetX - startX) * alpha;
            this.visualY = startY + (targetY - startY) * alpha;

            // Hitbox update only if alive
            if (hitbox.isActive()) {
                hitbox.setTransform(visualX, visualY, 0);
            }

            
            return;
        }

        this.elapsedTime += frameTime;

        // Makes the shooed animal move faster than usual
        if (goDirection != 0) {
            // Speed up when frightened
            this.moveDuration = 0.2f;

            if (elapsedTime >= 0.1f) { // React quickly
                int nextX = gridX;
                int nextY = gridY;

                switch (goDirection) {
                    // Right
                    case 1:
                        nextX++;
                        break;
                    // Left
                    case 2:
                        nextX--;
                        break;
                    // Up
                    case 3:
                        nextY++;
                        break;
                    // Down
                    case 4:
                        nextY--;
                        break;
                }
                startMove(nextX, nextY);

                elapsedTime = 0;
            }
            return;
        } else {
            // Normal walking speed
            this.moveDuration = 0.5f;
        }

        // Normal loop
        if (elapsedTime >= 1.3) {
            if (Math.abs(player.currentPosition().getX() - gridX)
                    + Math.abs(player.currentPosition().getY() - gridY) < 7) {
                moveTowardsPlayer(map);
            } else {
                moveTowardsMatureCrop(map);
            }
            elapsedTime = 0;
        }
    }

    /**
     * Checks if the player is currently shooing and whether this animal is on the targeted tile.
     * If hit: disables hitbox + marks animal as dead + sets escape direction based on player facing.
     */
    // Implements the shooing functionality for the player and the snail
    public void animalShooCheck() {
        if (this.isAlive) {
            if (player.isShooing()) {
                int targetTileX = player.facingTile().getX();
                int targetTileY = player.facingTile().getY();

                // sometimes didnt work only for the visual so we check both to be safe
                boolean hitLogical = (this.gridX == targetTileX && this.gridY == targetTileY);
                // the +0.5 centers it on the tile, found in debugging
                boolean hitVisual = Math.abs(this.visualX - (targetTileX + 0.5f)) < 0.9f
                        && Math.abs(this.visualY - (targetTileY + 0.5f)) < 0.9f;

                if (hitLogical || hitVisual) {

                    // No hitboxes
                    this.hitbox.setActive(false);
                    //this.setAlive(false);

                    // 3. Set Direction
                    if (player.getFacingDirection() == player.getRIGHT()) {
                        this.setRight();
                    } else if (player.getFacingDirection() == player.getLEFT()) {
                        this.setLeft();
                    } else if (player.getFacingDirection() == player.getUP()) {
                        this.setUp();
                    } else if (player.getFacingDirection() == player.getDOWN()) {
                        this.setDown();
                    }
                }
            }
        }
    }

    /**
     * checks if a tile is protected by a scarecrow
     * animals avoid these tiles if they are within range
     * 
     * @param targetX x coordinate to check
     * @param targetY y coordinate to check
     * @param map     the game map with all objects
     * @return true if protected by scarecrow
     */
    public boolean isScaredOfTile(float targetX, float targetY, GameMap map) {
        int safeDistance = 3;
        for (Scarecrow scarecrow : map.getScarecrows()) {
            if (scarecrow.isVisible()){
                float distance = Math.abs(targetX - scarecrow.getX()) + Math.abs(targetY - scarecrow.getY());
                if (distance <= safeDistance) {
                    return true;
                }
            }

        }

        return false;
    }
    public void destroyBody(World world) {
        if (hitbox != null) {
            world.destroyBody(hitbox);
            hitbox = null;
        }
    }

    /**
     * Returns the correct sprite/animation frame for the concrete animal type.
     *
     * @return texture region for rendering this animal
     */
    @Override
    public abstract TextureRegion getCurrentAppearance();

    @Override
    public float getX() {
        return visualX;
    }

    @Override
    public float getY() {
        return visualY;
    }

    public boolean isAlive() {
        return isAlive;
    }


    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    public void setRight() {
        this.goDirection = 1;
    }

    public void setLeft() {
        this.goDirection = 2;
    }

    public void setUp() {
        this.goDirection = 3;
    }

    public void setDown() {
        this.goDirection = 4;
    }

    /**
     * Returns the logical tile position of the animal (grid-based).
     *
     * @return current tile position
     */
    public Position getCurrentPosition() {
        return new Position((int) visualX, (int) visualY);
    }
}