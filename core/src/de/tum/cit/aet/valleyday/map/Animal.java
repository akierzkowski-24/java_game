package de.tum.cit.aet.valleyday.map;

import java.util.Random;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

public abstract class Animal implements Drawable {
    private int x;
    private int y;
    private float elapsedTime;
    Player player;
    // checks if the snail is alive
    private boolean isAlive;
    private int goDirection = 0;

    public Animal(int x, int y, Player player) {
        this.x = x;
        this.y = y;
        this.player = player;
        isAlive = true;
    }

    // Generates a random int between 0-3 and moves in one of the directions
    public void moveRandomDirection() {
        int Direction = (int) (Math.random() * 4);
        switch (Direction) {
            case 0:
                x++;
                break;
            case 1:
                x--;
                break;
            case 2:
                y++;
                break;
            case 3:
                y--;
                break;
        }
    }

    public void moveTowardsPlayer() {
        float x_distance = (int) player.getX() - x;
        float y_distance = (int) player.getY() - y;
        if (x_distance > 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y++;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x++;
                        break;
                    case 1:
                        y++;
                        break;
                }
            }
        } else if (x_distance < 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x--;
                        break;
                    case 1:
                        y--;
                        break;
                }
            }
        } else if (x_distance > 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x++;
                        break;
                    case 1:
                        y--;
                        break;
                }
            }
        }

        else if (x_distance < 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y++;
            } else if (x_distance == y_distance) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x--;
                        break;
                    case 1:
                        y++;
                        break;
                }
            }
        }

        else if (x_distance > 0 && y_distance == 0) {
            x++;
        } else if (x_distance == 0 && y_distance > 0) {
            y++;
        } else if (x_distance < 0 && y_distance == 0) {
            x--;
        } else if (x_distance == 0 && y_distance < 0) {
            y--;
        }
    }

    // Makes the Snail move in random direction every 1.3 seconds
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        // Makes the shooed animal move faster than usual
        if (goDirection != 0 && elapsedTime >= 0.4) {
            // moves to the set direction from shooing
            switch (goDirection) {
                case 1:
                    x++;
                    elapsedTime = 0;
                    return;
                case 2:
                    x--;
                    elapsedTime = 0;
                    return;
                case 3:
                    y++;
                    elapsedTime = 0;
                    return;
                case 4:
                    y--;
                    elapsedTime = 0;
                    return;

            }}
            if (elapsedTime >= 1.3) {
                if (Math.abs((int) player.getX() - x) + Math.abs((int) player.getY() - y) < 9) {
                moveTowardsPlayer();
            } else {
                moveRandomDirection();
            }
            elapsedTime = 0;
            }



    }

    // Implements the shooing functionality for the player and the snail, the snail
    // flees after beeing shoed
    public void animalShooCheck() {
        if (this.isAlive) {
            // if (this.player.isShooing()) {
            // we check if there is 1 tile distance for the shooing spot between player and
            // the animal
            /*
             * int checkX = (int) player.getX();
             * int checkY = (int) player.getY();
             * if (player.getFacingDirection() == player.getRIGHT()) {
             * checkX++;
             * } else if (player.getFacingDirection() == player.getLEFT()) {
             * checkX--;
             * } else if (player.getFacingDirection() == player.getUP()) {
             * checkY++;
             * } else if (player.getFacingDirection() == player.getDOWN()) {
             * checkY--;
             * }
             */
            // if the animal is on the tile that is being shooed we setAlive to false
            if (player.isShooing() && player.facingTile().equals(new Position(
                    Math.round(this.getX()), Math.round(this.getY())))) {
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

}
