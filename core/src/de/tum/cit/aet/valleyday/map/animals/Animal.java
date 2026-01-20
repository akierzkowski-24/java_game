package de.tum.cit.aet.valleyday.map.animals;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.map.Position;
import de.tum.cit.aet.valleyday.texture.Drawable;

public abstract class Animal implements Drawable {
    private int x;
    private int y;
    public float elapsedTime;
    public float animationTime; // just for the animations
    Player player;
    // checks if the snail is alive
    private boolean isAlive;
    private int goDirection = 0;
    private final Body hitbox;

    public Animal(World world, int x, int y, Player player) {
        this.x = x;
        this.y = y;
        this.player = player;
        isAlive = true;
        this.hitbox = createHitbox(world, x, y);
    }
    // Hitbox creator for the animal
    private Body createHitbox(World world, float startX, float startY) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(startX, startY);

        Body body = world.createBody(bodyDef);

        CircleShape circle = new CircleShape();
        circle.setRadius(0.48f);
        body.createFixture(circle, 1.0f);
        circle.dispose();

        body.setUserData(this);
        return body;
}
    /** Generates a random int between 0-3 and moves in one of the directions 
     * checks if there is a fence or an animal on the possible movement tile, 
     * if so does not move there
     */

    public void moveRandomDirection(GameMap map) {
        for (int tries = 0; tries < 4; tries++){
        int Direction = (int) (Math.random() * 4);
        switch (Direction) {
            case 0:
                if (map.isAnimalOnTile(x+ 1, y, this) || map.isFenceOnTile(x + 1, y)) continue;
                x++;
                return;
            case 1:
                if (map.isAnimalOnTile(x- 1, y, this)|| map.isFenceOnTile(x - 1, y)) continue;
                x--;
                return;
            case 2:
                if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) continue;
                y++;
                return;
            case 3:
                if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) continue;
                y--;
                return;
        }
    }
    }

    /** Moves in the direction of the player, moves towards x or y direction 
     * depending on which is larger differece playerX - x, or playerY - Y
     * also checks if there is a fence or another animal at the
     * tile it plans to move to, if so does not go there
     */
    public void moveTowardsPlayer(GameMap map) {
        int playerX = player.currentPosition().getX();
        int playerY = player.currentPosition().getY();

        float x_distance = playerX - x;
        float y_distance = playerY - y;

        if (x_distance > 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x + 1, y, this) || map.isFenceOnTile(x + 1, y)) return;
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) return;
                y++;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        if (map.isAnimalOnTile(x + 1, y, this) || map.isFenceOnTile(x + 1, y)) return;
                        x++;
                        break;
                    case 1:
                        if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) return;
                        y++;
                        break;
                }
            }

        } else if (x_distance < 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x - 1, y, this) || map.isFenceOnTile(x - 1, y)) return;
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) return;
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        if (map.isAnimalOnTile(x - 1, y, this) || map.isFenceOnTile(x - 1, y)) return;
                        x--;
                        break;
                    case 1:
                        if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) return;
                        y--;
                        break;
                }
            }

        } else if (x_distance > 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x + 1, y, this) || map.isFenceOnTile(x + 1, y)) return;
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) return;
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        if (map.isAnimalOnTile(x + 1, y, this) || map.isFenceOnTile(x + 1, y)) return;
                        x++;
                        break;
                    case 1:
                        if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) return;
                        y--;
                        break;
                }
            }
        }

        else if (x_distance < 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x - 1, y, this) || map.isFenceOnTile(x - 1, y)) return;
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) return;
                y++;
            } else if (x_distance == y_distance) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x--;
                        if (map.isAnimalOnTile(x - 1, y, this) || map.isFenceOnTile(x - 1, y)) return;
                        break;
                    case 1:
                        y++;
                        if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) return;
                        break;
                }
            }
        }

        else if (x_distance > 0 && y_distance == 0) {
            if (map.isAnimalOnTile(x + 1, y, this) || map.isFenceOnTile(x + 1, y)) return;
            x++;
        } else if (x_distance == 0 && y_distance > 0) {
            if (map.isAnimalOnTile(x, y + 1, this) || map.isFenceOnTile(x, y + 1)) return;
            y++;
        } else if (x_distance < 0 && y_distance == 0) {
            if (map.isAnimalOnTile(x - 1, y, this) || map.isFenceOnTile(x - 1, y)) return;
            x--;
        } else if (x_distance == 0 && y_distance < 0) {
            if (map.isAnimalOnTile(x, y - 1, this) || map.isFenceOnTile(x, y - 1)) return;
            y--;
        }

        //if the position is reached
        if (getCurrentPosition().equals(player.currentPosition())){
            player.setEncounteredAnimal(true);
        }
    }

    // Makes the Snail move in random direction every 1.3 seconds
    public void tick(float frameTime, GameMap map) {
        this.elapsedTime += frameTime;
        this.animationTime += frameTime;

        // Makes the shooed animal move faster than usual
        if (goDirection != 0 && elapsedTime >= 0.4) {
            // moves to the set direction from shooing
            switch (goDirection) {
                case 1:
                    x++;
                    elapsedTime = 0;
                    hitbox.setTransform(x, y, 0);
                    return;
                case 2:
                    x--;
                    elapsedTime = 0;
                    hitbox.setTransform(x, y, 0);
                    return;
                case 3:
                    y++;
                    elapsedTime = 0;
                    hitbox.setTransform(x, y, 0);
                    return;
                case 4:
                    y--;
                    elapsedTime = 0;
                    return;

            }
        elapsedTime = 0;
        }
            
            if (elapsedTime >= 1.3) {
                if (Math.abs(player.currentPosition().getX() - x) + Math.abs(player.currentPosition().getY() - y) < 9) {
                moveTowardsPlayer(map);
            } else {
                moveRandomDirection(map);
            }
            elapsedTime = 0;
            }

    hitbox.setTransform(x, y, 0);

    }

    // Implements the shooing functionality for the player and the snail, the snail
    // flees after beeing shoed
    public void animalShooCheck() {
        if (this.isAlive) {
            // if the animal is on the tile that is being shooed we setAlive to false
            if (player.isShooing() &&  Math.abs(this.getX() - player.facingTile().getX()) < 0.9f 
                        && Math.abs(this.getY() - player.facingTile().getY()) < 0.9f){
                this.setAlive(false);
                // depending on the facingDirection we set "goDirection" to the facingDirection
                // so the animal flees in that direction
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
            // }
        }
    }

    @Override
    public abstract TextureRegion getCurrentAppearance();
    

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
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

    public Position getCurrentPosition(){
        return new Position(Math.round(getX()), Math.round(getY()));
    }

}
